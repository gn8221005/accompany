package com.accompany.business.department.domain.dto;

import com.accompany.business.department.domain.enums.DepartmentCategoryEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 科室新增与修改参数
 *
 * @author accompany
 */
@Data
@Schema(description = "科室新增与修改参数")
public class DepartmentDTO {

    @Schema(description = "科室名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "科室名称不能为空")
    @Size(max = 50, message = "科室名称不能超过50个字符")
    private String name;

    @Schema(description = "科室大类（1内科 2外科 3妇产科 4儿科 5五官科 6皮肤与医美 7肿瘤科 8精神心理科 9中医与康复 10其他临床与检查）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "科室大类不能为空")
    private DepartmentCategoryEnum category;

    @Schema(description = "排序号（升序）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "排序号不能为空")
    @Min(value = 0, message = "排序号不能小于0")
    @Max(value = 999999, message = "排序号不能超过999999")
    private Integer sortNum;
}
