package com.accompany.business.department.service.impl;

import com.accompany.business.department.domain.dto.DepartmentDTO;
import com.accompany.business.department.domain.dto.DepartmentQuery;
import com.accompany.business.department.domain.entity.Department;
import com.accompany.business.department.domain.vo.DepartmentVO;
import com.accompany.business.department.mapper.DepartmentMapper;
import com.accompany.business.department.service.DepartmentService;
import com.accompany.business.familiardepartment.service.AccompanyFamiliarDepartmentService;
import com.accompany.business.hospitaldepartment.service.HospitalDepartmentService;
import com.accompany.common.exception.ServiceException;
import com.accompany.common.utils.StringUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

/**
 * 标准科室服务实现
 *
 * @author accompany
 */
@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl extends ServiceImpl<DepartmentMapper, Department> implements DepartmentService {

    /** HospitalDepartmentService 依赖本服务，延迟获取避免构造期循环依赖 */
    private final ObjectProvider<HospitalDepartmentService> hospitalDepartmentServiceProvider;

    private final ObjectProvider<AccompanyFamiliarDepartmentService> familiarDepartmentServiceProvider;

    @Override
    public IPage<DepartmentVO> page(DepartmentQuery query) {
        Page<Department> page = new Page<>(query.getPageNum(), query.getPageSize());
        return lambdaQuery()
                .like(StringUtils.isNotBlank(query.getName()), Department::getName, StringUtils.trim(query.getName()))
                .eq(query.getCategory() != null, Department::getCategory, query.getCategory())
                .orderByAsc(Department::getSortNum)
                .orderByAsc(Department::getId)
                .page(page)
                .convert(DepartmentVO::from);
    }

    @Override
    public DepartmentVO get(Long id) {
        Department department = getById(id);
        return department == null ? null : DepartmentVO.from(department);
    }

    @Override
    public void insert(DepartmentDTO dto) {
        String name = dto.getName().trim();
        checkNameUnique(name, null);
        LocalDateTime now = LocalDateTime.now();
        Department department = new Department()
                .setName(name)
                .setCategory(dto.getCategory())
                .setSortNum(dto.getSortNum())
                .setCreateTime(now)
                .setUpdateTime(now)
                .setDeleted(0);
        save(department);
    }

    @Override
    public void update(Long id, DepartmentDTO dto) {
        if (getById(id) == null) {
            throw new ServiceException("科室不存在");
        }
        String name = dto.getName().trim();
        checkNameUnique(name, id);
        lambdaUpdate()
                .eq(Department::getId, id)
                .set(Department::getName, name)
                .set(Department::getCategory, dto.getCategory())
                .set(Department::getSortNum, dto.getSortNum())
                .set(Department::getUpdateTime, LocalDateTime.now())
                .update();
    }

    @Override
    public void remove(Long id) {
        long hospitalCount = hospitalDepartmentServiceProvider.getObject().countByDepartmentId(id);
        if (hospitalCount > 0) {
            throw new ServiceException("该科室已被 " + hospitalCount + " 家医院关联，无法删除，请先解除关联");
        }
        long attendantCount = familiarDepartmentServiceProvider.getObject().countByDepartmentId(id);
        if (attendantCount > 0) {
            throw new ServiceException("该科室已被陪诊师熟悉科室引用，无法删除");
        }
        removeById(id);
    }

    private void checkNameUnique(String name, Long excludeId) {
        boolean exists = lambdaQuery()
                .eq(Department::getName, name)
                .ne(excludeId != null, Department::getId, excludeId)
                .exists();
        if (exists) {
            throw new ServiceException("科室名称已存在");
        }
    }
}
