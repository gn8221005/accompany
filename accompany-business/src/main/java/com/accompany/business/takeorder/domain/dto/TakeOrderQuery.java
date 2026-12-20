package com.accompany.business.takeorder.domain.dto;

import com.accompany.business.takeorder.domain.enums.TakeOrderStatusEnum;
import com.accompany.common.core.domain.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.List;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 接单列表查询条件
 *
 * @author accompany
 */
@Data
@Schema(description = "接单列表查询条件")
public class TakeOrderQuery extends BaseEntity {

    @Schema(description = "页码")
    @Min(value = 1, message = "页码不正确")
    private Integer pageNum = 1;

    @Schema(description = "每页条数")
    @Min(value = 1, message = "每页条数不正确")
    @Max(value = 100, message = "每页最多查询100条")
    private Integer pageSize = 10;

    @Schema(description = "订单编号，模糊匹配")
    @Size(max = 50, message = "订单编号不能超过50个字符")
    private String orderNo;

    @Schema(description = "医院名称，模糊匹配")
    @Size(max = 255, message = "医院名称不能超过255个字符")
    private String itemHospitalName;

    @Schema(description = "陪诊师姓名，模糊匹配")
    @Size(max = 255, message = "陪诊师姓名不能超过255个字符")
    private String attendantName;

    @Schema(description = "就诊人姓名，模糊匹配")
    @Size(max = 255, message = "就诊人姓名不能超过255个字符")
    private String itemPatientName;

    @Schema(description = "接单状态列表")
    private List<TakeOrderStatusEnum> statusList;

    @Schema(description = "状态更新时间开始（yyyy-MM-dd）")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate beginTime;

    @Schema(description = "状态更新时间结束（yyyy-MM-dd）")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate endTime;
}
