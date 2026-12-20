package com.accompany.web.controller.attendantapply;

import com.accompany.business.attendantapply.domain.dto.ApplicationQuery;
import com.accompany.business.attendantapply.domain.dto.ApplicationReviewDTO;
import com.accompany.business.attendantapply.domain.vo.ApplicationVO;
import com.accompany.business.attendantapply.service.ApplicationService;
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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 陪诊师申请管理
 *
 * @author accompany
 */
@Slf4j
@Tag(name = "陪诊师申请管理", description = "陪诊师申请管理接口")
@RestController("adminAttendantApplicationController")
@RequestMapping("/attendant-application")
@RequiredArgsConstructor
public class AttendantApplyController extends BaseController {

    private final ApplicationService applicationService;

    @Operation(summary = "申请分页列表")
    @GetMapping("/list")
    public TableDataInfo list(@Validated ApplicationQuery query) {
        log.info("查询陪诊师申请列表，入参：{}", query);
        IPage<ApplicationVO> page = applicationService.page(query);
        TableDataInfo data = getDataTable(page.getRecords());
        data.setTotal(page.getTotal());
        return data;
    }

    @Operation(summary = "查询申请详情")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@Parameter(description = "申请ID") @PathVariable Long id) {
        log.info("查询陪诊师申请详情，id：{}", id);
        return success(applicationService.getDetail(new ScopedIdQuery(id)));
    }

    @Operation(summary = "审核申请")
    @Log(title = "陪诊师申请管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{id}/review")
    public AjaxResult review(@Parameter(description = "申请ID") @PathVariable Long id,
                             @Validated @RequestBody ApplicationReviewDTO dto) {
        log.info("审核陪诊师申请，id：{}，入参：{}", id, dto);
        applicationService.review(new ScopedIdQuery(id), dto);
        return success();
    }
}
