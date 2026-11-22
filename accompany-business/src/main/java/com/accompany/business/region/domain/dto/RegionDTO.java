package com.accompany.business.region.domain.dto;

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
public class RegionDTO {

    @NotBlank(message = "地区名称不能为空")
    @Size(max = 100, message = "地区名称不能超过100个字符")
    private String regionName;

    @NotBlank(message = "地区代码不能为空")
    @Pattern(regexp = "^[1-9]\\d{0,18}$", message = "地区代码必须为不含前导零的正整数字符串")
    private String regionCode;

    @NotNull(message = "请选择地区级别")
    @Min(value = 1, message = "地区级别不正确")
    @Max(value = 3, message = "地区级别不正确")
    private Integer regionLevel;

    @NotNull(message = "请选择上级地区")
    private Long parentId;

    @NotNull(message = "请选择归属部门")
    private Long deptId;

    @NotNull(message = "排序不能为空")
    @Min(value = 0, message = "排序必须为非负整数")
    private Integer sortNum;
}
