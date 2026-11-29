package com.accompany.business.hospitalitem.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 医院服务项目与价格入参
 *
 * @author accompany
 */
@Data
@Schema(description = "医院服务项目与价格入参")
public class HospitalItemDTO {

    @Schema(description = "服务项目ID")
    @NotNull(message = "服务项目不能为空")
    @Min(value = 1, message = "服务项目不正确")
    private Long itemId;

    @Schema(description = "价格，单位：分")
    @NotNull(message = "请输入价格")
    @Min(value = 1, message = "价格必须大于0")
    @Max(value = 99999999, message = "价格不能超过999999.99元")
    private Integer price;
}
