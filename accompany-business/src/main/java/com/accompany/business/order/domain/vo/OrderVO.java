package com.accompany.business.order.domain.vo;

import com.accompany.business.order.domain.enums.OrderStatusEnum;
import com.accompany.business.order.domain.entity.OrderRecord;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 管理端订单列表项
 *
 * @author accompany
 */
@Data
@Schema(description = "管理端订单列表项")
public class OrderVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "订单ID")
    private Long id;

    @Schema(description = "下单用户ID")
    private Long userId;

    @Schema(description = "订单编号")
    private String orderNo;

    @Schema(description = "订单状态")
    private OrderStatusEnum orderStatus;

    @Schema(description = "订单总金额（分）")
    private Integer totalAmount;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @Schema(description = "状态更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @Schema(description = "医院名称")
    private String itemHospitalName;

    @Schema(description = "服务项目名称")
    private String itemName;

    @Schema(description = "就诊人姓名")
    private String itemPatientName;

    @Schema(description = "与下单人的关系：1父母、2本人、3子女、4配偶、5其他")
    private String itemRelation;

    public static OrderVO from(OrderRecord orderRecord) {
        OrderVO vo = new OrderVO();
        vo.setId(orderRecord.getId());
        vo.setUserId(orderRecord.getUserId());
        vo.setOrderNo(orderRecord.getOrderNo());
        vo.setOrderStatus(orderRecord.getOrderStatus());
        vo.setTotalAmount(orderRecord.getTotalAmount());
        vo.setCreateTime(orderRecord.getCreateTime());
        vo.setUpdateTime(orderRecord.getUpdateTime());
        return vo;
    }
}
