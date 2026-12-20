package com.accompany.business.familiardepartment.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 陪诊师熟悉科室关联
 *
 * @author accompany
 */
@Data
@Accessors(chain = true)
@TableName("accompany_familiar_department")
public class AccompanyFamiliarDepartment implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 陪诊师ID */
    private Long accompanyingMedicalAttendantId;

    /** 医院ID */
    private Long hospitalId;

    /** 科室ID */
    private Long departmentId;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    /** 逻辑删除：0否，1是 */
    private Integer deleted;
}
