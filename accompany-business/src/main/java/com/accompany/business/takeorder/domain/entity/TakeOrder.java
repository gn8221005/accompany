package com.accompany.business.takeorder.domain.entity;

import com.accompany.business.takeorder.domain.enums.TakeOrderStatusEnum;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 接单记录
 *
 * @author accompany
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("take_order")
public class TakeOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long orderId;

    private Long accompanyingMedicalAttendantId;

    private Integer expectedIncome;

    private TakeOrderStatusEnum status;

    @TableField("startTime")
    private LocalDateTime startTime;

    @TableField("endTime")
    private LocalDateTime endTime;

    private Long activeOrder;

    private Long deptId;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private Integer deleted;
}
