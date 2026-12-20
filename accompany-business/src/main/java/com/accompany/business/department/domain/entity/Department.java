package com.accompany.business.department.domain.entity;

import com.accompany.business.department.domain.enums.DepartmentCategoryEnum;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 标准科室
 *
 * @author accompany
 */
@Data
@Accessors(chain = true)
@TableName("department")
public class Department implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 科室名称 */
    private String name;

    /** 科室大类（1-10） */
    private DepartmentCategoryEnum category;

    /** 排序号（升序） */
    private Integer sortNum;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    /** 逻辑删除：0否，1是 */
    private Integer deleted;
}
