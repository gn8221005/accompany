package com.accompany.business.bookingnotice.service;

import com.accompany.business.bookingnotice.domain.dto.BookingNoticeDTO;
import com.accompany.business.bookingnotice.domain.dto.BookingNoticeQuery;
import com.accompany.business.bookingnotice.domain.entity.BookingNotice;
import com.accompany.business.bookingnotice.domain.vo.BookingNoticeOptionVO;
import com.accompany.business.bookingnotice.domain.vo.BookingNoticeVO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 预订须知服务
 *
 * @author accompany
 */
public interface BookingNoticeService extends IService<BookingNotice> {

    IPage<BookingNoticeVO> page(BookingNoticeQuery query);

    List<BookingNoticeOptionVO> listOptions();

    BookingNoticeVO get(Long id);

    void insert(BookingNoticeDTO dto);

    void update(Long id, BookingNoticeDTO dto);

    void remove(Long id);
}
