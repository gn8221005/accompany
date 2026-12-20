package com.accompany.business.order.domain.entity;

import com.accompany.business.order.domain.enums.OrderStatusEnum;
import com.accompany.business.order.domain.enums.OrderTakeStatusEnum;
import com.accompany.business.order.domain.enums.PayStatusEnum;
import com.accompany.business.order.domain.enums.RefundStatusEnum;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 订单
 *
 * @author accompany
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("order_record")
public class OrderRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String orderNo;

    private Long userId;

    private Long appointmentId;

    private Long hospitalId;

    private OrderStatusEnum orderStatus;

    private Integer productPrice;

    private Integer productQuantity;

    private Integer totalAmount;

    private Integer payAmount;

    private PayStatusEnum payStatus;

    private LocalDateTime payExpireTime;

    private LocalDateTime payTime;

    private RefundStatusEnum refundStatus;

    private LocalDateTime refundTime;

    private String remark;

    private String openId;

    private String transactionId;

    private String refundNo;

    private Integer refundAmount;

    private String refundId;

    private Long deptId;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private Integer deleted;

    private Integer expectedIncome;

    private OrderTakeStatusEnum takeStatus;
}
