package com.accompany.business.region.service.impl;

import com.accompany.business.region.domain.dto.RegionCityQuery;
import com.accompany.business.region.domain.dto.RegionDTO;
import com.accompany.business.region.domain.dto.RegionQuery;
import com.accompany.business.region.domain.dto.RegionSortDTO;
import com.accompany.business.region.domain.entity.Region;
import com.accompany.business.region.domain.vo.RegionCityVO;
import com.accompany.business.region.domain.vo.RegionOptionVO;
import com.accompany.business.region.domain.vo.RegionVO;
import com.accompany.business.region.mapper.RegionMapper;
import com.accompany.business.region.service.RegionService;
import com.accompany.common.annotation.DataScope;
import com.accompany.common.exception.ServiceException;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 地区管理服务实现
 *
 * @author accompany
 */
@Service
@RequiredArgsConstructor
public class RegionServiceImpl extends ServiceImpl<RegionMapper, Region>
        implements RegionService {

    /** 端侧选择树只返回省、市两级；保存仍支持区县级。 */
    private static final int OPTION_MAX_LEVEL = 2;

    private final RegionMapper regionMapper;

    @Override
    @DataScope(deptAlias = "r")
    public List<RegionVO> list(RegionQuery query) {
        return regionMapper.selectRegionList(query).stream()
                .map(RegionVO::from)
                .toList();
    }

    @Override
    @DataScope(deptAlias = "r")
    public List<RegionVO> tree(RegionQuery query) {
        List<RegionVO> rows = list(query);
        Map<Long, RegionVO> nodes = rows.stream()
                .collect(Collectors.toMap(RegionVO::getId, vo -> vo, (a, b) -> a, LinkedHashMap::new));
        List<RegionVO> roots = new ArrayList<>();
        for (RegionVO row : rows) {
            RegionVO parent = nodes.get(row.getParentId());
            if (parent == null) {
                roots.add(row);
            } else {
                parent.getChildren().add(row);
            }
        }
        return roots;
    }

    @Override
    @DataScope(deptAlias = "r")
    public List<RegionCityVO> cityOptions(RegionCityQuery query) {
        return regionMapper.selectCityOptions(query);
    }

    @Override
    public RegionVO get(Long id) {
        Region region = getById(id);
        return region == null ? null : RegionVO.from(region);
    }

    @Override
    public void insert(RegionDTO dto) {
        long id = parseCode(dto.getRegionCode());
        if (getById(id) != null
                || lambdaQuery().eq(Region::getRegionCode, dto.getRegionCode()).count() > 0) {
            throw new ServiceException("地区代码已存在");
        }
        validateParent(dto.getRegionLevel(), dto.getParentId());

        Region region = new Region()
                .setId(id)
                .setParentId(dto.getParentId())
                .setRegionName(dto.getRegionName().trim())
                .setRegionCode(dto.getRegionCode())
                .setRegionLevel(dto.getRegionLevel())
                .setDeptId(dto.getDeptId())
                .setSortNum(dto.getSortNum())
                .setCreateTime(LocalDateTime.now())
                .setUpdateTime(LocalDateTime.now())
                .setDeleted(0);
        save(region);
    }

    @Override
    public void update(Long id, RegionDTO dto) {
        Region old = getById(id);
        if (old == null) {
            throw new ServiceException("地区不存在或已被删除");
        }
        if (!Objects.equals(old.getRegionCode(), dto.getRegionCode())) {
            throw new ServiceException("地区代码不允许修改");
        }
        if (!Objects.equals(old.getRegionLevel(), dto.getRegionLevel())) {
            throw new ServiceException("地区级别不允许修改");
        }
        validateParent(dto.getRegionLevel(), dto.getParentId());

        lambdaUpdate()
                .eq(Region::getId, id)
                .set(Region::getParentId, dto.getParentId())
                .set(Region::getRegionName, dto.getRegionName().trim())
                .set(Region::getDeptId, dto.getDeptId())
                .set(Region::getSortNum, dto.getSortNum())
                .set(Region::getUpdateTime, LocalDateTime.now())
                .update();
    }

    @Override
    public void remove(Long id) {
        if (lambdaQuery().eq(Region::getParentId, id).count() > 0) {
            throw new ServiceException("该地区存在下级，请先删除下级地区");
        }
        removeById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSort(RegionSortDTO dto) {
        List<Long> ids = dto.getItems().stream()
                .map(RegionSortDTO.Item::getId)
                .toList();
        if (ids.size() != ids.stream().distinct().count()) {
            throw new ServiceException("排序数据无效");
        }
        long count = lambdaQuery()
                .in(Region::getId, ids)
                .count();
        if (count != ids.size()) {
            throw new ServiceException("排序数据无效");
        }

        LocalDateTime now = LocalDateTime.now();
        List<Region> updates = dto.getItems().stream()
                .map(item -> new Region()
                        .setId(item.getId())
                        .setSortNum(item.getSortNum())
                        .setUpdateTime(now))
                .toList();
        updateBatchById(updates);
    }

    @Override
    public List<RegionOptionVO> optionTree() {
        List<Region> rows = lambdaQuery()
                .le(Region::getRegionLevel, OPTION_MAX_LEVEL)
                .orderByAsc(Region::getSortNum)
                .orderByAsc(Region::getId)
                .list();
        Map<Long, RegionOptionVO> nodes = rows.stream()
                .collect(Collectors.toMap(Region::getId, RegionOptionVO::from,
                        (a, b) -> a, LinkedHashMap::new));
        List<RegionOptionVO> roots = new ArrayList<>();
        for (Region row : rows) {
            RegionOptionVO node = nodes.get(row.getId());
            RegionOptionVO parent = nodes.get(row.getParentId());
            if (parent == null) {
                roots.add(node);
            } else {
                parent.getChildren().add(node);
            }
        }
        // 直辖市省、市同名时只返回市级节点，避免端侧出现“北京市 > 北京市”。
        List<RegionOptionVO> normalized = new ArrayList<>();
        for (RegionOptionVO root : roots) {
            if (root.getLevel() != null && root.getLevel() == 1
                    && root.getChildren().size() == 1
                    && root.getChildren().get(0).getName().equals(root.getName())) {
                normalized.add(root.getChildren().get(0));
            } else {
                normalized.add(root);
            }
        }
        return normalized;
    }

    private long parseCode(String value) {
        try {
            return Long.parseLong(value);
        } catch (NumberFormatException e) {
            throw new ServiceException("地区代码超出可用范围");
        }
    }

    private void validateParent(Integer level, Long parentId) {
        if (level == 1) {
            if (parentId != 0L) {
                throw new ServiceException("省级地区不能设置上级地区");
            }
            return;
        }
        Region parent = getById(parentId);
        if (parent == null
                || (level == 2 && parent.getRegionLevel() != 1)
                || (level == 3 && parent.getRegionLevel() != 1 && parent.getRegionLevel() != 2)) {
            throw new ServiceException("地区上级或层级不正确");
        }
    }
}
