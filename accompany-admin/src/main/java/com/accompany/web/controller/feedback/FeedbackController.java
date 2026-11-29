package com.accompany.web.controller.feedback;

import com.accompany.business.feedback.domain.dto.FeedbackQuery;
import com.accompany.business.feedback.domain.vo.FeedbackVO;
import com.accompany.business.feedback.service.FeedbackService;
import com.accompany.common.annotation.Log;
import com.accompany.common.core.controller.BaseController;
import com.accompany.common.core.domain.AjaxResult;
import com.accompany.common.core.page.TableDataInfo;
import com.accompany.common.enums.BusinessType;
import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 建议反馈管理
 *
 * @author accompany
 */
@Slf4j
@Tag(name = "建议反馈管理", description = "建议反馈管理接口")
@RestController
@RequestMapping("/feedback")
@RequiredArgsConstructor
public class FeedbackController extends BaseController {

    private final FeedbackService feedbackService;

    @Operation(summary = "反馈分页列表")
    @GetMapping("/list")
    public TableDataInfo list(@Validated FeedbackQuery query) {
        log.info("查询反馈列表，入参：{}", query);
        IPage<FeedbackVO> page = feedbackService.page(query);
        TableDataInfo data = getDataTable(page.getRecords());
        data.setTotal(page.getTotal());
        return data;
    }

    @Operation(summary = "查询反馈详情")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@Parameter(description = "反馈ID") @PathVariable Long id) {
        log.info("查询反馈详情，id：{}", id);
        return success(feedbackService.get(id));
    }

    @Operation(summary = "批量删除反馈")
    @Log(title = "建议反馈管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@Parameter(description = "反馈ID，多个用逗号分隔") @PathVariable List<Long> ids) {
        log.info("批量删除反馈，ids：{}", ids);
        feedbackService.remove(ids);
        return success();
    }
}
