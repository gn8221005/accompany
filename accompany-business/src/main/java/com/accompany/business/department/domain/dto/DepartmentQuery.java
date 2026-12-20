package com.accompany.business.department.domain.dto;

import com.accompany.business.department.domain.enums.DepartmentCategoryEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 科室列表查询条件
 *
 * @author accompany
 */
@Data
@Schema(description = "科室列表查询条件")
public class DepartmentQuery {

    @Schema(description = "页码")
    @Min(value = 1, message = "页码不正确")
    private Integer pageNum = 1;

    @Schema(description = "每页条数")
    @Min(value = 1, message = "每页条数不正确")
    @Max(value = 100, message = "每页最多查询100条")
    private Integer pageSize = 10;

    @Schema(description = "科室名称，模糊匹配")
    @Size(max = 50, message = "科室名称不能超过50个字符")
    private String name;

    @Schema(description = "科室大类（1-10）")
    private DepartmentCategoryEnum category;
}
