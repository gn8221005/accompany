package com.accompany.business.hospitaldepartment.domain.vo;

import com.accompany.business.department.domain.entity.Department;
import com.accompany.business.department.domain.enums.DepartmentCategoryEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 医院开设科室配置项
 *
 * @author accompany
 */
@Data
@Schema(description = "医院开设科室配置项")
public class HospitalDepartmentOptionVO {

    @Schema(description = "科室ID")
    private Long departmentId;

    @Schema(description = "科室名称")
    private String departmentName;

    @Schema(description = "科室大类（1-10）")
    private DepartmentCategoryEnum category;

    @Schema(description = "排序号")
    private Integer sortNum;

    @Schema(description = "该医院是否已开设")
    private Boolean enabled;

    public static HospitalDepartmentOptionVO from(Department department, boolean enabled) {
        HospitalDepartmentOptionVO vo = new HospitalDepartmentOptionVO();
        vo.setDepartmentId(department.getId());
        vo.setDepartmentName(department.getName());
        vo.setCategory(department.getCategory());
        vo.setSortNum(department.getSortNum());
        vo.setEnabled(enabled);
        return vo;
    }
}
