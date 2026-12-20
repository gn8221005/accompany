package com.accompany.web.controller.home;

import com.accompany.business.home.service.HomeService;
import com.accompany.common.core.controller.BaseController;
import com.accompany.common.core.domain.AjaxResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 管理端首页统计
 *
 * @author accompany
 */
@Slf4j
@Tag(name = "首页统计", description = "管理端首页统计接口")
@RestController("adminHomeController")
@RequestMapping("/home/statistics")
@RequiredArgsConstructor
public class HomeController extends BaseController {

    private final HomeService homeService;

    @Operation(summary = "统计各类业务数量")
    @GetMapping
    public AjaxResult getTypeNumber() {
        log.info("统计首页各类业务数量");
        return success(homeService.getTypeNumber());
    }

    @Operation(summary = "近 N 天每日订单数")
    @GetMapping("/order-count/{dateRange}")
    public AjaxResult getOrderCount(@Parameter(description = "天数") @PathVariable Integer dateRange) {
        log.info("统计每日订单数，天数：{}", dateRange);
        return success(homeService.getOrderCount(dateRange));
    }

    @Operation(summary = "近 N 天每日订单支付金额")
    @GetMapping("/order-amount/{dateRange}")
    public AjaxResult getOrderAmount(@Parameter(description = "天数") @PathVariable Integer dateRange) {
        log.info("统计每日订单支付金额，天数：{}", dateRange);
        return success(homeService.getOrderAmount(dateRange));
    }

    @Operation(summary = "各订单状态数量")
    @GetMapping("/order-status-count")
    public AjaxResult getOrderStatusCount() {
        log.info("统计各订单状态数量");
        return success(homeService.getOrderStatusCount());
    }
}
