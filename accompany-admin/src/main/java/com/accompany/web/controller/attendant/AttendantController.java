package com.accompany.web.controller.attendant;

import com.accompany.business.attendant.domain.dto.AttendantDTO;
import com.accompany.business.attendant.domain.dto.AttendantQuery;
import com.accompany.business.attendant.domain.enums.AttendantStatusEnum;
import com.accompany.business.attendant.domain.vo.AttendantVO;
import com.accompany.business.attendant.service.AttendantService;
import com.accompany.business.takeorder.service.TakeOrderService;
import com.accompany.common.annotation.Log;
import com.accompany.common.core.controller.BaseController;
import com.accompany.common.core.domain.AjaxResult;
import com.accompany.common.core.domain.ScopedIdQuery;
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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 陪诊师管理
 *
 * @author accompany
 */
@Slf4j
@Tag(name = "陪诊师管理", description = "陪诊师管理接口")
@RestController("adminAttendantController")
@RequestMapping("/attendant")
@RequiredArgsConstructor
public class AttendantController extends BaseController {

    private final AttendantService attendantService;

    private final TakeOrderService takeOrderService;

    @Operation(summary = "陪诊师分页列表")
    @GetMapping("/list")
    public TableDataInfo list(@Validated AttendantQuery query) {
        log.info("查询陪诊师列表，入参：{}", query);
        IPage<AttendantVO> page = attendantService.page(query);
        TableDataInfo data = getDataTable(page.getRecords());
        data.setTotal(page.getTotal());
        return data;
    }

    @Operation(summary = "查询陪诊师编辑资料")
    @GetMapping("/update-info/{id}")
    public AjaxResult getUpdateInfo(@Parameter(description = "陪诊师ID") @PathVariable Long id) {
        log.info("查询陪诊师编辑资料，id：{}", id);
        return success(attendantService.getUpdateInfo(new ScopedIdQuery(id)));
    }

    @Operation(summary = "查询陪诊师详情")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@Parameter(description = "陪诊师ID") @PathVariable Long id) {
        log.info("查询陪诊师详情，id：{}", id);
        return success(attendantService.getDetail(new ScopedIdQuery(id)));
    }

    @Operation(summary = "查询陪诊师最近接单")
    @GetMapping("/{id}/recent-orders")
    public AjaxResult getRecentOrders(@Parameter(description = "陪诊师ID") @PathVariable Long id) {
        log.info("查询陪诊师最近接单，id：{}", id);
        attendantService.getDetail(new ScopedIdQuery(id));
        return success(takeOrderService.listRecentByAttendantId(id, 3));
    }

    @Operation(summary = "修改陪诊师资料")
    @Log(title = "陪诊师管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{id}")
    public AjaxResult edit(@Parameter(description = "陪诊师ID") @PathVariable Long id,
                           @Validated @RequestBody AttendantDTO dto) {
        log.info("修改陪诊师资料，id：{}，入参：{}", id, dto);
        attendantService.update(new ScopedIdQuery(id), dto);
        return success();
    }

    @Operation(summary = "启用或禁用陪诊师账号")
    @Log(title = "陪诊师管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{id}/status/{status}")
    public AjaxResult changeStatus(@Parameter(description = "陪诊师ID") @PathVariable Long id,
                                   @Parameter(description = "账号状态：0启用、1禁用") @PathVariable Integer status) {
        log.info("启用或禁用陪诊师账号，id：{}，状态：{}", id, status);
        attendantService.changeStatus(new ScopedIdQuery(id), AttendantStatusEnum.fromCode(status));
        return success();
    }

    @Operation(summary = "删除陪诊师")
    @Log(title = "陪诊师管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public AjaxResult remove(@Parameter(description = "陪诊师ID") @PathVariable Long id) {
        log.info("删除陪诊师，id：{}", id);
        attendantService.remove(new ScopedIdQuery(id));
        return success();
    }
}
