package com.accompany.business.order.domain.vo;

import com.accompany.business.order.domain.enums.OrderStatusEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 管理端订单详情
 *
 * @author accompany
 */
@Data
@Schema(description = "管理端订单详情")
public class OrderDetailVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "订单编号")
    private String orderNo;

    @Schema(description = "订单状态")
    private OrderStatusEnum orderStatus;

    @Schema(description = "下单时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @Schema(description = "期望就诊时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime serviceTime;

    @Schema(description = "预期收益（分）")
    private Integer expectedIncome;

    @Schema(description = "订单备注")
    private String remark;

    @Schema(description = "项目单价（分）")
    private Integer productPrice;

    @Schema(description = "项目数量")
    private Integer productQuantity;

    @Schema(description = "订单总金额（分）")
    private Integer totalAmount;

    @Schema(description = "支付金额（分）")
    private Integer payAmount;

    @Schema(description = "支付时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime payTime;

    @Schema(description = "退款时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime refundTime;

    @Schema(description = "退款金额（分）")
    private Integer refundAmount;

    @Schema(description = "下单人联系电话")
    private String concatPhone;

    @Schema(description = "项目名称")
    private String itemName;

    @Schema(description = "项目描述")
    private String itemDescription;

    @Schema(description = "项目服务内容")
    private String itemServiceContent;

    @Schema(description = "医院名称")
    private String itemHospitalName;

    @Schema(description = "就诊科室")
    private String departmentName;

    @Schema(description = "就诊人姓名")
    private String itemPatientName;

    @Schema(description = "就诊人电话")
    private String itemPatientPhone;

    @Schema(description = "其它需求")
    private String demand;
}
