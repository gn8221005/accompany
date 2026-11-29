package com.accompany.business.hospitalitem.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 医院-服务项目关联
 *
 * @author gn
 * @since 2026-08-16
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("hospital_item")
public class HospitalItem implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 医院ID */
    private Long hospitalId;

    /** 服务项目ID */
    private Long itemId;

    /** 价格，单位：分 */
    private Integer price;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    /** 逻辑删除：0 否，1 是 */
    private Integer deleted;
}
