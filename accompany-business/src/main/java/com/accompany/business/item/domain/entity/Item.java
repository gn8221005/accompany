package com.accompany.business.item.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 服务信息（项目）
 *
 * @author accompany
 */
@Data
@Accessors(chain = true)
@TableName("item")
public class Item implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 服务图片地址 */
    private String avatar;

    /** 服务名称 */
    private String name;

    /** 服务描述 */
    private String description;

    /** 预订须知ID */
    private Long noticeId;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    /** 逻辑删除：0 否，1 是 */
    private Integer deleted;
}
