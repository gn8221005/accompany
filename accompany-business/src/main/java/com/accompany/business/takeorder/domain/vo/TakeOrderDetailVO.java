package com.accompany.business.takeorder.domain.vo;

import com.accompany.business.takeorder.domain.enums.TakeOrderStatusEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 管理端接单详情
 *
 * @author accompany
 */
@Data
@Schema(description = "管理端接单详情")
public class TakeOrderDetailVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "订单编号")
    private String orderNo;

    @Schema(description = "接单状态")
    private TakeOrderStatusEnum status;

    @Schema(description = "下单时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @Schema(description = "服务开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    @Schema(description = "服务结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    @Schema(description = "预计收益（分）")
    private Integer expectedIncome;

    @Schema(description = "订单备注")
    private String remark;

    @Schema(description = "应付金额（分）")
    private Integer totalAmount;

    @Schema(description = "支付金额（分）")
    private Integer payAmount;

    @Schema(description = "支付时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime payTime;

    @Schema(description = "下单人联系电话")
    private String concatPhone;

    @Schema(description = "项目名称")
    private String itemName;

    @Schema(description = "医院名称")
    private String itemHospitalName;

    @Schema(description = "预约时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime serviceTime;

    @Schema(description = "就诊人姓名")
    private String itemPatientName;

    @Schema(description = "就诊人电话")
    private String itemPatientPhone;

    @Schema(description = "其它需求")
    private String demand;
}
