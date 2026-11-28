package com.accompany.web.controller.hospital;

import com.accompany.business.hospital.domain.dto.HospitalDTO;
import com.accompany.business.hospital.domain.dto.HospitalQuery;
import com.accompany.business.hospital.domain.vo.HospitalVO;
import com.accompany.business.hospital.service.HospitalService;
import com.accompany.common.annotation.Log;
import com.accompany.common.core.controller.BaseController;
import com.accompany.common.core.domain.AjaxResult;
import com.accompany.common.core.page.TableDataInfo;
import com.accompany.common.enums.BusinessType;
import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 医院管理
 *
 * @author accompany
 */
@Slf4j
@Tag(name = "医院管理", description = "医院管理接口")
@RestController("adminHospitalController")
@RequestMapping("/hospital")
@RequiredArgsConstructor
public class HospitalController extends BaseController {

    private final HospitalService hospitalService;

    @Operation(summary = "查询医院城市选项")
    @GetMapping("/city-options")
    public AjaxResult cityOptions() {
        log.info("查询医院城市选项");
        return success(hospitalService.cityOptions());
    }

    @Operation(summary = "医院分页列表")
    @GetMapping("/list")
    public TableDataInfo list(@Validated HospitalQuery query) {
        log.info("查询医院列表，入参：{}", query);
        IPage<HospitalVO> page = hospitalService.page(query);
        TableDataInfo data = getDataTable(page.getRecords());
        data.setTotal(page.getTotal());
        return data;
    }

    @Operation(summary = "查询医院详情")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@Parameter(description = "医院ID") @PathVariable Long id) {
        log.info("查询医院详情，id：{}", id);
        return success(hospitalService.get(id));
    }

    @Operation(summary = "新增医院")
    @Log(title = "医院管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody HospitalDTO dto) {
        log.info("新增医院，入参：{}", dto);
        hospitalService.insert(dto);
        return success();
    }

    @Operation(summary = "修改医院")
    @Log(title = "医院管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{id}")
    public AjaxResult edit(@Parameter(description = "医院ID") @PathVariable Long id,
                           @Validated @RequestBody HospitalDTO dto) {
        log.info("修改医院，id：{}，入参：{}", id, dto);
        hospitalService.update(id, dto);
        return success();
    }

    @Operation(summary = "删除医院")
    @Log(title = "医院管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public AjaxResult remove(@Parameter(description = "医院ID") @PathVariable Long id) {
        log.info("删除医院，id：{}", id);
        hospitalService.remove(id);
        return success();
    }
}
