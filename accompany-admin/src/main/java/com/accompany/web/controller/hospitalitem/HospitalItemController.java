package com.accompany.web.controller.hospitalitem;

import com.accompany.business.hospitalitem.domain.dto.HospitalItemSaveDTO;
import com.accompany.business.hospitalitem.domain.vo.HospitalItemOptionVO;
import com.accompany.business.hospitalitem.service.IHospitalItemService;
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
 * 医院服务项目与价格管理
 *
 * @author accompany
 */
@Slf4j
@Tag(name = "医院服务项目", description = "医院支持的服务项目与价格")
@RestController
@RequestMapping("/hospital/{hospitalId}/items")
@RequiredArgsConstructor
public class HospitalItemController extends BaseController {

    private final IHospitalItemService hospitalItemService;

    @Operation(summary = "查询医院服务项目配置选项")
    @GetMapping("/options")
    public AjaxResult options(@Parameter(description = "医院ID") @PathVariable Long hospitalId) {
        log.info("查询医院服务项目配置选项，hospitalId：{}", hospitalId);
        List<HospitalItemOptionVO> options = hospitalItemService.listOptions(hospitalId);
        return success(options);
    }

    @Operation(summary = "保存医院服务项目与价格")
    @Log(title = "医院服务项目", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult save(@Parameter(description = "医院ID") @PathVariable Long hospitalId,
                           @Validated @RequestBody HospitalItemSaveDTO dto) {
        log.info("保存医院服务项目，hospitalId：{}，入参：{}", hospitalId, dto);
        hospitalItemService.updateItems(hospitalId, dto);
        return success();
    }
}
