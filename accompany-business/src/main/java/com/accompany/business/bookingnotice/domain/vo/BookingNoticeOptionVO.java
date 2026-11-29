package com.accompany.business.bookingnotice.domain.vo;

import com.accompany.business.bookingnotice.domain.entity.BookingNotice;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 预订须知选项（选择弹窗用，不含 Markdown 正文）
 *
 * @author accompany
 */
@Data
@Schema(description = "预订须知选项")
public class BookingNoticeOptionVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "预订须知ID")
    private Long id;

    @Schema(description = "预订须知名称")
    private String name;

    @Schema(description = "预约时间说明")
    private String appointmentTime;

    @Schema(description = "接单时间说明")
    private String acceptOrderTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    public static BookingNoticeOptionVO from(BookingNotice notice) {
        BookingNoticeOptionVO vo = new BookingNoticeOptionVO();
        vo.setId(notice.getId());
        vo.setName(notice.getName());
        vo.setAppointmentTime(notice.getAppointmentTime());
        vo.setAcceptOrderTime(notice.getAcceptOrderTime());
        vo.setUpdateTime(notice.getUpdateTime());
        return vo;
    }
}
