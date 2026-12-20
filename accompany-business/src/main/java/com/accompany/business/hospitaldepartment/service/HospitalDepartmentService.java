package com.accompany.business.hospitaldepartment.service;

import com.accompany.business.hospitaldepartment.domain.dto.HospitalDepartmentSaveDTO;
import com.accompany.business.hospitaldepartment.domain.entity.HospitalDepartment;
import com.accompany.business.hospitaldepartment.domain.vo.HospitalDepartmentOptionVO;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 医院-科室关联服务
 *
 * @author accompany
 */
public interface HospitalDepartmentService extends IService<HospitalDepartment> {

    List<HospitalDepartmentOptionVO> listOptions(Long hospitalId);

    void updateDepartments(Long hospitalId, HospitalDepartmentSaveDTO dto);

    long countByDepartmentId(Long departmentId);
}
