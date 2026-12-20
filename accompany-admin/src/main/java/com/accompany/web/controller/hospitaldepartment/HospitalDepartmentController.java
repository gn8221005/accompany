package com.accompany.web.controller.hospitaldepartment;

import com.accompany.business.hospitaldepartment.domain.dto.HospitalDepartmentSaveDTO;
import com.accompany.business.hospitaldepartment.domain.vo.HospitalDepartmentOptionVO;
import com.accompany.business.hospitaldepartment.service.HospitalDepartmentService;
import com.accompany.common.annotation.Log;
import com.accompany.common.core.controller.BaseController;
import com.accompany.common.core.domain.AjaxResult;
import com.accompany.common.enums.BusinessType;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 医院开设科室管理
 *
 * @author accompany
 */
@Slf4j
@Tag(name = "医院开设科室", description = "医院支持的门诊科室配置")
@RestController
@RequestMapping("/hospital/{hospitalId}/departments")
@RequiredArgsConstructor
public class HospitalDepartmentController extends BaseController {

    private final HospitalDepartmentService hospitalDepartmentService;

    @Operation(summary = "查询医院开设科室配置选项")
    @GetMapping("/options")
    public AjaxResult options(@Parameter(description = "医院ID") @PathVariable Long hospitalId) {
        log.info("查询医院开设科室配置选项，hospitalId：{}", hospitalId);
        List<HospitalDepartmentOptionVO> options = hospitalDepartmentService.listOptions(hospitalId);
        return success(options);
    }

    @Operation(summary = "保存医院开设科室")
    @Log(title = "医院开设科室", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult save(@Parameter(description = "医院ID") @PathVariable Long hospitalId,
                           @Validated @RequestBody HospitalDepartmentSaveDTO dto) {
        log.info("保存医院开设科室，hospitalId：{}，入参：{}", hospitalId, dto);
        hospitalDepartmentService.updateDepartments(hospitalId, dto);
        return success();
    }
}
