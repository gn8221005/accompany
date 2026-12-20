package com.accompany.business.hospitaldepartment.service.impl;

import com.accompany.business.department.domain.entity.Department;
import com.accompany.business.department.service.DepartmentService;
import com.accompany.business.hospital.domain.vo.HospitalVO;
import com.accompany.business.hospital.service.HospitalService;
import com.accompany.business.hospitaldepartment.domain.dto.HospitalDepartmentSaveDTO;
import com.accompany.business.hospitaldepartment.domain.entity.HospitalDepartment;
import com.accompany.business.hospitaldepartment.domain.vo.HospitalDepartmentOptionVO;
import com.accompany.business.hospitaldepartment.mapper.HospitalDepartmentMapper;
import com.accompany.business.hospitaldepartment.service.HospitalDepartmentService;
import com.accompany.common.exception.ServiceException;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 医院-科室关联服务实现
 *
 * @author accompany
 */
@Service
@RequiredArgsConstructor
public class HospitalDepartmentServiceImpl extends ServiceImpl<HospitalDepartmentMapper, HospitalDepartment>
        implements HospitalDepartmentService {

    private final HospitalService hospitalService;

    private final DepartmentService departmentService;

    @Override
    public List<HospitalDepartmentOptionVO> listOptions(Long hospitalId) {
        checkHospital(hospitalId);
        Set<Long> enabledIds = lambdaQuery()
                .select(HospitalDepartment::getDepartmentId)
                .eq(HospitalDepartment::getHospitalId, hospitalId)
                .list()
                .stream()
                .map(HospitalDepartment::getDepartmentId)
                .collect(Collectors.toSet());
        List<Department> departments = departmentService.lambdaQuery()
                .select(Department::getId, Department::getName, Department::getCategory, Department::getSortNum)
                .orderByAsc(Department::getCategory)
                .orderByAsc(Department::getSortNum)
                .orderByAsc(Department::getId)
                .list();
        return departments.stream()
                .map(dept -> HospitalDepartmentOptionVO.from(dept, enabledIds.contains(dept.getId())))
                .toList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDepartments(Long hospitalId, HospitalDepartmentSaveDTO dto) {
        checkHospital(hospitalId);
        List<Long> departmentIds = dto.getDepartmentIds();
        Set<Long> uniqueIds = new HashSet<>();
        for (Long departmentId : departmentIds) {
            if (!uniqueIds.add(departmentId)) {
                throw new ServiceException("科室重复");
            }
        }
        if (!uniqueIds.isEmpty()) {
            long count = departmentService.lambdaQuery().in(Department::getId, uniqueIds).count();
            if (count != uniqueIds.size()) {
                throw new ServiceException("存在不存在或已删除的科室");
            }
        }
        LocalDateTime now = LocalDateTime.now();
        lambdaUpdate()
                .eq(HospitalDepartment::getHospitalId, hospitalId)
                .set(HospitalDepartment::getDeleted, 1)
                .set(HospitalDepartment::getUpdateTime, now)
                .update();
        if (departmentIds.isEmpty()) {
            return;
        }
        List<HospitalDepartment> links = departmentIds.stream()
                .map(departmentId -> new HospitalDepartment()
                        .setHospitalId(hospitalId)
                        .setDepartmentId(departmentId)
                        .setCreateTime(now)
                        .setUpdateTime(now)
                        .setDeleted(0))
                .toList();
        saveBatch(links);
    }

    @Override
    public long countByDepartmentId(Long departmentId) {
        return lambdaQuery().eq(HospitalDepartment::getDepartmentId, departmentId).count();
    }

    private void checkHospital(Long hospitalId) {
        HospitalVO hospital = hospitalService.get(hospitalId);
        if (hospital == null) {
            throw new ServiceException("医院不存在");
        }
    }
}
