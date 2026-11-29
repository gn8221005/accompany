package com.accompany.business.bookingnotice.service.impl;

import com.accompany.business.bookingnotice.domain.dto.BookingNoticeDTO;
import com.accompany.business.bookingnotice.domain.dto.BookingNoticeQuery;
import com.accompany.business.bookingnotice.domain.entity.BookingNotice;
import com.accompany.business.bookingnotice.domain.vo.BookingNoticeOptionVO;
import com.accompany.business.bookingnotice.domain.vo.BookingNoticeVO;
import com.accompany.business.bookingnotice.mapper.BookingNoticeMapper;
import com.accompany.business.bookingnotice.service.BookingNoticeService;
import com.accompany.business.item.service.ItemService;
import com.accompany.common.exception.ServiceException;
import com.accompany.common.utils.StringUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

/**
 * 预订须知服务实现
 *
 * @author accompany
 */
@Service
@RequiredArgsConstructor
public class BookingNoticeServiceImpl extends ServiceImpl<BookingNoticeMapper, BookingNotice>
        implements BookingNoticeService {

    /** ItemService 也依赖本服务，延迟获取避免构造期循环依赖 */
    private final ObjectProvider<ItemService> itemServiceProvider;

    @Override
    public IPage<BookingNoticeVO> page(BookingNoticeQuery query) {
        Page<BookingNotice> page = new Page<>(query.getPageNum(), query.getPageSize());
        return lambdaQuery()
                .like(StringUtils.isNotBlank(query.getName()), BookingNotice::getName,
                        StringUtils.trim(query.getName()))
                .ge(query.getBeginTime() != null, BookingNotice::getCreateTime,
                        query.getBeginTime() == null ? null : query.getBeginTime().atStartOfDay())
                .lt(query.getEndTime() != null, BookingNotice::getCreateTime,
                        query.getEndTime() == null ? null : query.getEndTime().plusDays(1).atStartOfDay())
                .orderByDesc(BookingNotice::getCreateTime)
                .orderByDesc(BookingNotice::getId)
                .page(page)
                .convert(BookingNoticeVO::from);
    }

    @Override
    public List<BookingNoticeOptionVO> listOptions() {
        return lambdaQuery()
                .select(BookingNotice::getId, BookingNotice::getName,
                        BookingNotice::getAppointmentTime, BookingNotice::getAcceptOrderTime,
                        BookingNotice::getUpdateTime)
                .orderByDesc(BookingNotice::getCreateTime)
                .orderByDesc(BookingNotice::getId)
                .list()
                .stream()
                .map(BookingNoticeOptionVO::from)
                .toList();
    }

    @Override
    public BookingNoticeVO get(Long id) {
        BookingNotice notice = getById(id);
        return notice == null ? null : BookingNoticeVO.from(notice);
    }

    @Override
    public void insert(BookingNoticeDTO dto) {
        LocalDateTime now = LocalDateTime.now();
        BookingNotice notice = new BookingNotice()
                .setName(dto.getName().trim())
                .setAppointmentTime(dto.getAppointmentTime().trim())
                .setAcceptOrderTime(dto.getAcceptOrderTime().trim())
                .setServiceDesc(dto.getServiceDesc())
                .setServiceContent(dto.getServiceContent())
                .setCreateTime(now)
                .setUpdateTime(now)
                .setDeleted(0);
        save(notice);
    }

    @Override
    public void update(Long id, BookingNoticeDTO dto) {
        lambdaUpdate()
                .eq(BookingNotice::getId, id)
                .set(BookingNotice::getName, dto.getName().trim())
                .set(BookingNotice::getAppointmentTime, dto.getAppointmentTime().trim())
                .set(BookingNotice::getAcceptOrderTime, dto.getAcceptOrderTime().trim())
                .set(BookingNotice::getServiceDesc, dto.getServiceDesc())
                .set(BookingNotice::getServiceContent, dto.getServiceContent())
                .set(BookingNotice::getUpdateTime, LocalDateTime.now())
                .update();
    }

    @Override
    public void remove(Long id) {
        long count = itemServiceProvider.getObject().countByNoticeId(id);
        if (count > 0) {
            throw new ServiceException("该预订须知已被 " + count + " 个服务信息引用，无法删除，请先解除关联");
        }
        removeById(id);
    }
}
