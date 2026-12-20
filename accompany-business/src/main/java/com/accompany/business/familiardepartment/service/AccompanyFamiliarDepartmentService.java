package com.accompany.business.familiardepartment.service;

import com.accompany.business.familiardepartment.domain.entity.AccompanyFamiliarDepartment;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 陪诊师熟悉科室关联服务
 *
 * @author accompany
 */
public interface AccompanyFamiliarDepartmentService extends IService<AccompanyFamiliarDepartment> {

    long countByDepartmentId(Long departmentId);
}
