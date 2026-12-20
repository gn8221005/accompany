package com.accompany.business.withdraw.domain.dto;

import com.accompany.business.withdraw.domain.enums.WithdrawStatusEnum;
import com.accompany.common.core.domain.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 提现列表查询条件
 *
 * @author accompany
 */
@Data
@Schema(description = "提现列表查询条件")
public class WithdrawQuery extends BaseEntity {

    @Schema(description = "页码")
    @Min(value = 1, message = "页码不正确")
    private Integer pageNum = 1;

    @Schema(description = "每页条数")
    @Min(value = 1, message = "每页条数不正确")
    @Max(value = 100, message = "每页最多查询100条")
    private Integer pageSize = 10;

    @Schema(description = "陪诊师姓名，模糊匹配")
    @Size(max = 255, message = "陪诊师姓名不能超过255个字符")
    private String attendantName;

    @Schema(description = "提现状态")
    private WithdrawStatusEnum status;

    @Schema(description = "提现时间开始（yyyy-MM-dd）")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate beginTime;

    @Schema(description = "提现时间结束（yyyy-MM-dd）")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate endTime;
}
