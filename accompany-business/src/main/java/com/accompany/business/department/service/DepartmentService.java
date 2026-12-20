package com.accompany.business.department.service;

import com.accompany.business.department.domain.dto.DepartmentDTO;
import com.accompany.business.department.domain.dto.DepartmentQuery;
import com.accompany.business.department.domain.entity.Department;
import com.accompany.business.department.domain.vo.DepartmentVO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 标准科室服务
 *
 * @author accompany
 */
public interface DepartmentService extends IService<Department> {

    IPage<DepartmentVO> page(DepartmentQuery query);

    DepartmentVO get(Long id);

    void insert(DepartmentDTO dto);

    void update(Long id, DepartmentDTO dto);

    void remove(Long id);
}
