package com.accompany.business.item.service.impl;

import com.accompany.business.bookingnotice.domain.entity.BookingNotice;
import com.accompany.business.bookingnotice.service.BookingNoticeService;
import com.accompany.business.item.domain.dto.ItemDTO;
import com.accompany.business.item.domain.dto.ItemQuery;
import com.accompany.business.item.domain.entity.Item;
import com.accompany.business.item.domain.vo.ItemDetailVO;
import com.accompany.business.item.domain.vo.ItemVO;
import com.accompany.business.item.mapper.ItemMapper;
import com.accompany.business.item.service.ItemService;
import com.accompany.common.exception.ServiceException;
import com.accompany.common.utils.StringUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 服务信息服务实现
 *
 * @author accompany
 */
@Service
@RequiredArgsConstructor
public class ItemServiceImpl extends ServiceImpl<ItemMapper, Item> implements ItemService {

    private final BookingNoticeService bookingNoticeService;

    @Override
    public IPage<ItemVO> page(ItemQuery query) {
        Page<Item> page = new Page<>(query.getPageNum(), query.getPageSize());
        IPage<ItemVO> result = lambdaQuery()
                .like(StringUtils.isNotBlank(query.getName()), Item::getName, StringUtils.trim(query.getName()))
                .ge(query.getBeginTime() != null, Item::getCreateTime,
                        query.getBeginTime() == null ? null : query.getBeginTime().atStartOfDay())
                .lt(query.getEndTime() != null, Item::getCreateTime,
                        query.getEndTime() == null ? null : query.getEndTime().plusDays(1).atStartOfDay())
                .orderByDesc(Item::getCreateTime)
                .orderByDesc(Item::getId)
                .page(page)
                .convert(ItemVO::from);
        fillNoticeNames(result);
        return result;
    }

    @Override
    public ItemDetailVO get(Long id) {
        Item item = getById(id);
        if (item == null) {
            return null;
        }
        return ItemDetailVO.from(item,
                item.getNoticeId() == null ? null : bookingNoticeService.get(item.getNoticeId()));
    }

    @Override
    public long countByNoticeId(Long noticeId) {
        return lambdaQuery().eq(Item::getNoticeId, noticeId).count();
    }

    @Override
    public void insert(ItemDTO dto) {
        checkNotice(dto.getNoticeId());
        LocalDateTime now = LocalDateTime.now();
        Item item = new Item()
                .setName(dto.getName().trim())
                .setAvatar(dto.getAvatar())
                .setDescription(dto.getDescription().trim())
                .setNoticeId(dto.getNoticeId())
                .setCreateTime(now)
                .setUpdateTime(now)
                .setDeleted(0);
        save(item);
    }

    @Override
    public void update(Long id, ItemDTO dto) {
        checkNotice(dto.getNoticeId());
        lambdaUpdate()
                .eq(Item::getId, id)
                .set(Item::getName, dto.getName().trim())
                .set(Item::getAvatar, dto.getAvatar())
                .set(Item::getDescription, dto.getDescription().trim())
                .set(Item::getNoticeId, dto.getNoticeId())
                .set(Item::getUpdateTime, LocalDateTime.now())
                .update();
    }

    @Override
    public void remove(Long id) {
        removeById(id);
    }

    /**
     * 关联的预订须知必须存在（未删除）
     */
    private void checkNotice(Long noticeId) {
        if (noticeId == null) {
            return;
        }
        if (bookingNoticeService.lambdaQuery().eq(BookingNotice::getId, noticeId).count() == 0) {
            throw new ServiceException("预订须知不存在或已删除");
        }
    }

    /**
     * 一次 IN 查询批量填充本页的预订须知名称
     */
    private void fillNoticeNames(IPage<ItemVO> page) {
        Set<Long> noticeIds = page.getRecords().stream()
                .map(ItemVO::getNoticeId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        if (noticeIds.isEmpty()) {
            return;
        }
        Map<Long, String> names = bookingNoticeService.lambdaQuery()
                .select(BookingNotice::getId, BookingNotice::getName)
                .in(BookingNotice::getId, noticeIds)
                .list()
                .stream()
                .collect(Collectors.toMap(BookingNotice::getId, BookingNotice::getName));
        page.getRecords().forEach(vo -> vo.setNoticeName(names.get(vo.getNoticeId())));
    }
}
