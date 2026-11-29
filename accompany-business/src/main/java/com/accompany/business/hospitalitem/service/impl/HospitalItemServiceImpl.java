package com.accompany.business.hospitalitem.service.impl;

import com.accompany.business.hospital.domain.vo.HospitalVO;
import com.accompany.business.hospital.service.HospitalService;
import com.accompany.business.hospitalitem.domain.dto.HospitalItemDTO;
import com.accompany.business.hospitalitem.domain.dto.HospitalItemSaveDTO;
import com.accompany.business.hospitalitem.domain.entity.HospitalItem;
import com.accompany.business.hospitalitem.domain.vo.HospitalItemOptionVO;
import com.accompany.business.hospitalitem.mapper.HospitalItemMapper;
import com.accompany.business.hospitalitem.service.IHospitalItemService;
import com.accompany.business.item.domain.entity.Item;
import com.accompany.business.item.service.ItemService;
import com.accompany.common.exception.ServiceException;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 医院-服务项目关联服务实现
 *
 * @author gn
 * @since 2026-08-16
 */
@Service
@RequiredArgsConstructor
public class HospitalItemServiceImpl extends ServiceImpl<HospitalItemMapper, HospitalItem>
        implements IHospitalItemService {

    private final HospitalService hospitalService;

    private final ItemService itemService;

    @Override
    public List<HospitalItemOptionVO> listOptions(Long hospitalId) {
        checkHospital(hospitalId);
        List<Item> items = itemService.lambdaQuery()
                .select(Item::getId, Item::getAvatar, Item::getName, Item::getDescription)
                .orderByDesc(Item::getCreateTime)
                .orderByDesc(Item::getId)
                .list();
        if (items.isEmpty()) {
            return List.of();
        }
        Map<Long, Integer> prices = lambdaQuery()
                .eq(HospitalItem::getHospitalId, hospitalId)
                .list()
                .stream()
                .filter(link -> link.getPrice() != null)
                .collect(Collectors.toMap(HospitalItem::getItemId, HospitalItem::getPrice, (a, b) -> a));
        return items.stream()
                .map(item -> HospitalItemOptionVO.from(item, prices.get(item.getId())))
                .toList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateItems(Long hospitalId, HospitalItemSaveDTO dto) {
        checkHospital(hospitalId);
        List<HospitalItemDTO> items = dto.getItems();
        Set<Long> itemIds = new HashSet<>();
        for (HospitalItemDTO item : items) {
            if (!itemIds.add(item.getItemId())) {
                throw new ServiceException("服务项目重复");
            }
        }
        if (!itemIds.isEmpty()) {
            long count = itemService.lambdaQuery().in(Item::getId, itemIds).count();
            if (count != itemIds.size()) {
                throw new ServiceException("服务项目不存在或已删除");
            }
        }
        LocalDateTime now = LocalDateTime.now();
        lambdaUpdate()
                .eq(HospitalItem::getHospitalId, hospitalId)
                .set(HospitalItem::getDeleted, 1)
                .set(HospitalItem::getUpdateTime, now)
                .update();
        if (items.isEmpty()) {
            return;
        }
        List<HospitalItem> links = items.stream()
                .map(item -> new HospitalItem()
                        .setHospitalId(hospitalId)
                        .setItemId(item.getItemId())
                        .setPrice(item.getPrice())
                        .setCreateTime(now)
                        .setUpdateTime(now)
                        .setDeleted(0))
                .toList();
        saveBatch(links);
    }

    private void checkHospital(Long hospitalId) {
        HospitalVO hospital = hospitalService.get(hospitalId);
        if (hospital == null) {
            throw new ServiceException("医院不存在");
        }
    }
}
