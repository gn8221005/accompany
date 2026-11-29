package com.accompany.business.banner.service.impl;

import com.accompany.business.banner.domain.dto.BannerDTO;
import com.accompany.business.banner.domain.dto.BannerQuery;
import com.accompany.business.banner.domain.entity.Banner;
import com.accompany.business.banner.domain.vo.BannerVO;
import com.accompany.business.banner.mapper.BannerMapper;
import com.accompany.business.banner.service.BannerService;
import com.accompany.common.exception.ServiceException;
import com.accompany.common.utils.StringUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 轮播图服务实现
 *
 * @author accompany
 */
@Service
@RequiredArgsConstructor
public class BannerServiceImpl extends ServiceImpl<BannerMapper, Banner> implements BannerService {

    @Override
    public IPage<BannerVO> page(BannerQuery query) {
        Page<Banner> page = new Page<>(query.getPageNum(), query.getPageSize());
        return lambdaQuery()
                .like(StringUtils.isNotBlank(query.getTitle()), Banner::getTitle, StringUtils.trim(query.getTitle()))
                .eq(query.getBelongTo() != null, Banner::getBelongTo, query.getBelongTo())
                .eq(query.getStatus() != null, Banner::getStatus, query.getStatus())
                .ge(query.getBeginTime() != null, Banner::getCreateTime,
                        query.getBeginTime() == null ? null : query.getBeginTime().atStartOfDay())
                .lt(query.getEndTime() != null, Banner::getCreateTime,
                        query.getEndTime() == null ? null : query.getEndTime().plusDays(1).atStartOfDay())
                .orderByAsc(Banner::getBelongTo)
                .orderByAsc(Banner::getSortOrder)
                .orderByDesc(Banner::getCreateTime)
                .orderByDesc(Banner::getId)
                .page(page)
                .convert(BannerVO::from);
    }

    @Override
    public BannerVO get(Long id) {
        return BannerVO.from(getExisting(id));
    }

    @Override
    public void insert(BannerDTO dto) {
        checkTitle(dto.getTitle().trim(), dto.getBelongTo(), null);
        checkDateRange(dto.getStartTime(), dto.getEndTime());
        LocalDateTime now = LocalDateTime.now();
        Banner banner = new Banner()
                .setTitle(dto.getTitle().trim())
                .setImageUrl(dto.getImageUrl())
                .setLinkUrl(dto.getLinkUrl())
                .setBelongTo(dto.getBelongTo())
                .setSortOrder(dto.getSortOrder())
                .setStatus(dto.getStatus())
                .setIsAutoEnable(0)
                .setStartTime(dto.getStartTime() == null ? null : dto.getStartTime().atStartOfDay())
                .setEndTime(dto.getEndTime() == null ? null : dto.getEndTime().atStartOfDay())
                .setCreateTime(now)
                .setUpdateTime(now)
                .setDeleted(0);
        save(banner);
    }

    @Override
    public void update(Long id, BannerDTO dto) {
        getExisting(id);
        checkTitle(dto.getTitle().trim(), dto.getBelongTo(), id);
        checkDateRange(dto.getStartTime(), dto.getEndTime());
        lambdaUpdate()
                .eq(Banner::getId, id)
                .set(Banner::getTitle, dto.getTitle().trim())
                .set(Banner::getImageUrl, dto.getImageUrl())
                .set(Banner::getLinkUrl, dto.getLinkUrl())
                .set(Banner::getBelongTo, dto.getBelongTo())
                .set(Banner::getSortOrder, dto.getSortOrder())
                .set(Banner::getStatus, dto.getStatus())
                .set(Banner::getStartTime, dto.getStartTime() == null ? null : dto.getStartTime().atStartOfDay())
                .set(Banner::getEndTime, dto.getEndTime() == null ? null : dto.getEndTime().atStartOfDay())
                .set(Banner::getUpdateTime, LocalDateTime.now())
                .update();
    }

    @Override
    public void changeStatus(Long id, Integer status) {
        checkStatus(status);
        Banner banner = getExisting(id);
        if (Integer.valueOf(1).equals(status)
                && banner.getStartTime() != null && banner.getEndTime() != null) {
            LocalDate now = LocalDate.now();
            LocalDate startDate = banner.getStartTime().toLocalDate();
            LocalDate endDate = banner.getEndTime().toLocalDate();
            if (now.isBefore(startDate) || now.isAfter(endDate)) {
                throw new ServiceException("轮播图不在有效时间范围内，无法启用");
            }
        }
        lambdaUpdate()
                .eq(Banner::getId, id)
                .set(Banner::getStatus, status)
                .set(Banner::getUpdateTime, LocalDateTime.now())
                .update();
    }

    @Override
    public void autoEnable(Long id, Integer autoEnable) {
        checkStatus(autoEnable);
        getExisting(id);
        lambdaUpdate()
                .eq(Banner::getId, id)
                .set(Banner::getIsAutoEnable, autoEnable)
                .set(Banner::getUpdateTime, LocalDateTime.now())
                .update();
    }

    @Override
    public void remove(List<Long> ids) {
        Set<Long> uniqueIds = new LinkedHashSet<>(ids);
        List<Banner> banners = lambdaQuery().in(Banner::getId, uniqueIds).list();
        if (banners.size() != uniqueIds.size()) {
            throw new ServiceException("轮播图不存在，无法删除");
        }
        if (banners.stream().anyMatch(banner -> Integer.valueOf(1).equals(banner.getStatus()))) {
            throw new ServiceException("启用中的轮播图不能删除，请先禁用");
        }
        removeByIds(uniqueIds);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void refreshAutoStatus() {
        LocalDate now = LocalDate.now();
        List<Banner> updates = new ArrayList<>();
        for (Banner banner : lambdaQuery().list()) {
            if (banner.getStartTime() == null || banner.getEndTime() == null) {
                continue;
            }
            LocalDate startDate = banner.getStartTime().toLocalDate();
            LocalDate endDate = banner.getEndTime().toLocalDate();
            boolean inRange = !now.isBefore(startDate) && !now.isAfter(endDate);
            if (!inRange && Integer.valueOf(1).equals(banner.getStatus())) {
                banner.setStatus(0);
                banner.setUpdateTime(LocalDateTime.now());
                updates.add(banner);
            } else if (inRange && Integer.valueOf(0).equals(banner.getIsAutoEnable())
                    && !Integer.valueOf(1).equals(banner.getStatus())) {
                banner.setStatus(1);
                banner.setUpdateTime(LocalDateTime.now());
                updates.add(banner);
            }
        }
        if (!updates.isEmpty()) {
            updateBatchById(updates);
        }
    }

    private Banner getExisting(Long id) {
        Banner banner = getById(id);
        if (banner == null) {
            throw new ServiceException("轮播图不存在");
        }
        return banner;
    }

    private void checkTitle(String title, Integer belongTo, Long excludeId) {
        boolean exists = lambdaQuery()
                .eq(Banner::getTitle, title)
                .eq(Banner::getBelongTo, belongTo)
                .ne(excludeId != null, Banner::getId, excludeId)
                .exists();
        if (exists) {
            throw new ServiceException("该标题在所属端中已存在");
        }
    }

    private void checkDateRange(LocalDate startTime, LocalDate endTime) {
        if (startTime != null && endTime != null && endTime.isBefore(startTime)) {
            throw new ServiceException("失效日期不能早于生效日期");
        }
    }

    private void checkStatus(Integer status) {
        if (status == null || (status != 0 && status != 1)) {
            throw new ServiceException("状态不正确");
        }
    }
}
