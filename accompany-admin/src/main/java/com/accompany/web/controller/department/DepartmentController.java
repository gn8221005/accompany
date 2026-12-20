package com.accompany.web.controller.department;

import com.accompany.business.department.domain.dto.DepartmentDTO;
import com.accompany.business.department.domain.dto.DepartmentQuery;
import com.accompany.business.department.domain.vo.DepartmentVO;
import com.accompany.business.department.service.DepartmentService;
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
import org.springframework.security.access.prepost.PreAuthorize;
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
 * 科室管理（平台级配置，按钮级权限）
 *
 * @author accompany
 */
@Slf4j
@Tag(name = "科室管理", description = "平台标准科室管理接口")
@RestController("adminDepartmentController")
@RequestMapping("/department")
@RequiredArgsConstructor
public class DepartmentController extends BaseController {

    private final DepartmentService departmentService;

    @Operation(summary = "科室分页列表")
    @PreAuthorize("@ss.hasPermi('department:list')")
    @GetMapping("/list")
    public TableDataInfo list(@Validated DepartmentQuery query) {
        log.info("查询科室列表，入参：{}", query);
        IPage<DepartmentVO> page = departmentService.page(query);
        TableDataInfo data = getDataTable(page.getRecords());
        data.setTotal(page.getTotal());
        return data;
    }

    @Operation(summary = "查询科室详情")
    @PreAuthorize("@ss.hasPermi('department:query')")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@Parameter(description = "科室ID") @PathVariable Long id) {
        log.info("查询科室详情，id：{}", id);
        return success(departmentService.get(id));
    }

    @Operation(summary = "新增科室")
    @PreAuthorize("@ss.hasPermi('department:add')")
    @Log(title = "科室管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody DepartmentDTO dto) {
        log.info("新增科室，入参：{}", dto);
        departmentService.insert(dto);
        return success();
    }

    @Operation(summary = "修改科室")
    @PreAuthorize("@ss.hasPermi('department:edit')")
    @Log(title = "科室管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{id}")
    public AjaxResult edit(@Parameter(description = "科室ID") @PathVariable Long id,
                           @Validated @RequestBody DepartmentDTO dto) {
        log.info("修改科室，id：{}，入参：{}", id, dto);
        departmentService.update(id, dto);
        return success();
    }

    @Operation(summary = "删除科室")
    @PreAuthorize("@ss.hasPermi('department:remove')")
    @Log(title = "科室管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public AjaxResult remove(@Parameter(description = "科室ID") @PathVariable Long id) {
        log.info("删除科室，id：{}", id);
        departmentService.remove(id);
        return success();
    }
}
