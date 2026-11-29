package com.accompany.business.banner.domain.vo;

import com.accompany.business.banner.domain.entity.Banner;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 轮播图展示对象
 *
 * @author accompany
 */
@Data
@Schema(description = "轮播图展示对象")
public class BannerVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "轮播图ID")
    private Long id;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "图片地址")
    private String imageUrl;

    @Schema(description = "链接地址")
    private String linkUrl;

    @Schema(description = "所属端：1用户端，2陪诊端")
    private Integer belongTo;

    @Schema(description = "排序")
    private Integer sortOrder;

    @Schema(description = "状态：0禁用，1启用")
    private Integer status;

    @Schema(description = "是否自动启用：0是，1否")
    private Integer isAutoEnable;

    @Schema(description = "生效日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startTime;

    @Schema(description = "失效日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endTime;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    public static BannerVO from(Banner banner) {
        BannerVO vo = new BannerVO();
        vo.setId(banner.getId());
        vo.setTitle(banner.getTitle());
        vo.setImageUrl(banner.getImageUrl());
        vo.setLinkUrl(banner.getLinkUrl());
        vo.setBelongTo(banner.getBelongTo());
        vo.setSortOrder(banner.getSortOrder());
        vo.setStatus(banner.getStatus());
        vo.setIsAutoEnable(banner.getIsAutoEnable());
        vo.setStartTime(banner.getStartTime() == null ? null : banner.getStartTime().toLocalDate());
        vo.setEndTime(banner.getEndTime() == null ? null : banner.getEndTime().toLocalDate());
        vo.setCreateTime(banner.getCreateTime());
        vo.setUpdateTime(banner.getUpdateTime());
        return vo;
    }
}
