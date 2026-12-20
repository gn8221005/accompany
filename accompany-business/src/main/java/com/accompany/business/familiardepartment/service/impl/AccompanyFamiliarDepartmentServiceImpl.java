package com.accompany.business.familiardepartment.service.impl;

import com.accompany.business.familiardepartment.domain.entity.AccompanyFamiliarDepartment;
import com.accompany.business.familiardepartment.mapper.AccompanyFamiliarDepartmentMapper;
import com.accompany.business.familiardepartment.service.AccompanyFamiliarDepartmentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 陪诊师熟悉科室关联服务实现
 *
 * @author accompany
 */
@Service
public class AccompanyFamiliarDepartmentServiceImpl
        extends ServiceImpl<AccompanyFamiliarDepartmentMapper, AccompanyFamiliarDepartment>
        implements AccompanyFamiliarDepartmentService {

    @Override
    public long countByDepartmentId(Long departmentId) {
        return lambdaQuery().eq(AccompanyFamiliarDepartment::getDepartmentId, departmentId).count();
    }
}
