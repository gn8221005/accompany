package com.accompany.business.department.domain.vo;

import com.accompany.business.department.domain.entity.Department;
import com.accompany.business.department.domain.enums.DepartmentCategoryEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 管理端科室信息响应
 *
 * @author accompany
 */
@Data
@Schema(description = "管理端科室信息响应")
public class DepartmentVO {

    @Schema(description = "科室ID")
    private Long id;

    @Schema(description = "科室名称")
    private String name;

    @Schema(description = "科室大类（1-10）")
    private DepartmentCategoryEnum category;

    @Schema(description = "排序号")
    private Integer sortNum;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    public static DepartmentVO from(Department department) {
        DepartmentVO vo = new DepartmentVO();
        vo.setId(department.getId());
        vo.setName(department.getName());
        vo.setCategory(department.getCategory());
        vo.setSortNum(department.getSortNum());
        vo.setCreateTime(department.getCreateTime());
        vo.setUpdateTime(department.getUpdateTime());
        return vo;
    }
}
