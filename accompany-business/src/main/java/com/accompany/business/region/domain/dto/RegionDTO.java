package com.accompany.business.region.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 地区新增/修改入参
 *
 * @author accompany
 */
@Data
@Schema(description = "地区新增/修改入参")
public class RegionDTO {

    @Schema(description = "地区名称")
    @NotBlank(message = "地区名称不能为空")
    @Size(max = 100, message = "地区名称不能超过100个字符")
    private String regionName;

    @Schema(description = "地区代码")
    @NotBlank(message = "地区代码不能为空")
    @Pattern(regexp = "^[1-9]\\d{0,18}$", message = "地区代码必须为不含前导零的正整数字符串")
    private String regionCode;

    @Schema(description = "地区级别：1省、2市、3区县")
    @NotNull(message = "请选择地区级别")
    @Min(value = 1, message = "地区级别不正确")
    @Max(value = 3, message = "地区级别不正确")
    private Integer regionLevel;

    @Schema(description = "上级地区ID，省级为0")
    @NotNull(message = "请选择上级地区")
    private Long parentId;

    @Schema(description = "归属部门ID")
    @NotNull(message = "请选择归属部门")
    private Long deptId;

    @Schema(description = "排序")
    @NotNull(message = "排序不能为空")
    @Min(value = 0, message = "排序必须为非负整数")
    private Integer sortNum;
}
