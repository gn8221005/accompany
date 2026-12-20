package com.accompany.web.controller.withdraw;

import com.accompany.business.withdraw.domain.dto.WithdrawQuery;
import com.accompany.business.withdraw.domain.dto.WithdrawReviewDTO;
import com.accompany.business.withdraw.domain.vo.WithdrawVO;
import com.accompany.business.withdraw.service.WithdrawService;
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
 * 提现管理
 *
 * @author accompany
 */
@Slf4j
@Tag(name = "提现管理", description = "提现管理接口")
@RestController("adminWithdrawController")
@RequestMapping("/withdraw")
@RequiredArgsConstructor
public class WithdrawController extends BaseController {

    private final WithdrawService withdrawService;

    @Operation(summary = "提现分页列表")
    @GetMapping("/list")
    public TableDataInfo list(@Validated WithdrawQuery query) {
        log.info("查询提现列表，入参：{}", query);
        IPage<WithdrawVO> page = withdrawService.page(query);
        TableDataInfo data = getDataTable(page.getRecords());
        data.setTotal(page.getTotal());
        return data;
    }

    @Operation(summary = "查询提现详情")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@Parameter(description = "提现ID") @PathVariable Long id) {
        log.info("查询提现详情，id：{}", id);
        return success(withdrawService.getDetail(new ScopedIdQuery(id)));
    }

    @Operation(summary = "审核提现申请")
    @Log(title = "提现管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{id}/review")
    public AjaxResult review(@Parameter(description = "提现ID") @PathVariable Long id,
                             @Validated @RequestBody WithdrawReviewDTO dto) {
        log.info("审核提现申请，id：{}，入参：{}", id, dto);
        withdrawService.review(new ScopedIdQuery(id), dto);
        return success();
    }
}
