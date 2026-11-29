package com.accompany.business.banner.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 轮播图
 *
 * @author gn
 * @since 2026-08-16
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("banner")
public class Banner implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 标题 */
    private String title;

    /** 图片地址 */
    private String imageUrl;

    /** 链接地址 */
    private String linkUrl;

    /** 所属端：1用户端，2陪诊端 */
    private Integer belongTo;

    /** 排序 */
    private Integer sortOrder;

    /** 状态：0禁用，1启用 */
    private Integer status;

    /** 是否自动启用：0是，1否 */
    private Integer isAutoEnable;

    /** 生效日期 */
    private LocalDateTime startTime;

    /** 失效日期 */
    private LocalDateTime endTime;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    /** 逻辑删除：0否，1是 */
    private Integer deleted;
}
