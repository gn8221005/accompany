package com.accompany.business.item.domain.vo;

import com.accompany.business.item.domain.entity.Item;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 服务信息列表展示对象
 *
 * @author accompany
 */
@Data
@Schema(description = "服务信息展示对象")
public class ItemVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "服务信息ID")
    private Long id;

    @Schema(description = "服务图片地址")
    private String avatar;

    @Schema(description = "服务名称")
    private String name;

    @Schema(description = "服务描述")
    private String description;

    @Schema(description = "预订须知ID")
    private Long noticeId;

    @Schema(description = "预订须知名称")
    private String noticeName;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    public static ItemVO from(Item item) {
        ItemVO vo = new ItemVO();
        fill(vo, item);
        return vo;
    }

    protected static void fill(ItemVO vo, Item item) {
        vo.setId(item.getId());
        vo.setAvatar(item.getAvatar());
        vo.setName(item.getName());
        vo.setDescription(item.getDescription());
        vo.setNoticeId(item.getNoticeId());
        vo.setCreateTime(item.getCreateTime());
        vo.setUpdateTime(item.getUpdateTime());
    }
}
