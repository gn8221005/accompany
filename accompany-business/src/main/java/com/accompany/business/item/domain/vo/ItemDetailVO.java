package com.accompany.business.item.domain.vo;

import com.accompany.business.bookingnotice.domain.vo.BookingNoticeVO;
import com.accompany.business.item.domain.entity.Item;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 服务信息详情（含关联的预订须知）
 *
 * @author accompany
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "服务信息详情")
public class ItemDetailVO extends ItemVO {

    private static final long serialVersionUID = 1L;

    @Schema(description = "关联的预订须知，未关联时为空")
    private BookingNoticeVO notice;

    public static ItemDetailVO from(Item item, BookingNoticeVO notice) {
        ItemDetailVO vo = new ItemDetailVO();
        fill(vo, item);
        vo.setNotice(notice);
        vo.setNoticeName(notice == null ? null : notice.getName());
        return vo;
    }
}
