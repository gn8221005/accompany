package com.accompany.business.takeorder.domain.vo;

import com.accompany.business.takeorder.domain.entity.TakeOrder;
import com.accompany.business.takeorder.domain.enums.TakeOrderStatusEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 管理端接单列表项
 *
 * @author accompany
 */
@Data
@Schema(description = "管理端接单列表项")
public class TakeOrderVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "接单ID")
    private Long id;

    @Schema(description = "订单编号")
    private String orderNo;

    @Schema(description = "接单状态")
    private TakeOrderStatusEnum status;

    @Schema(description = "预计收益（分）")
    private Integer expectedIncome;

    @Schema(description = "接单时间")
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

    @Schema(description = "陪诊师姓名")
    private String attendantName;

    public static TakeOrderVO from(TakeOrder takeOrder) {
        TakeOrderVO vo = new TakeOrderVO();
        vo.setId(takeOrder.getId());
        vo.setStatus(takeOrder.getStatus());
        vo.setExpectedIncome(takeOrder.getExpectedIncome());
        vo.setCreateTime(takeOrder.getCreateTime());
        vo.setUpdateTime(takeOrder.getUpdateTime());
        return vo;
    }
}
