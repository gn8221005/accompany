package com.accompany.web.controller.order;

import com.accompany.business.order.domain.dto.OrderQuery;
import com.accompany.business.order.domain.vo.OrderVO;
import com.accompany.business.order.service.OrderService;
import com.accompany.common.core.controller.BaseController;
import com.accompany.common.core.domain.AjaxResult;
import com.accompany.common.core.domain.ScopedIdQuery;
import com.accompany.common.core.page.TableDataInfo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 订单管理
 *
 * @author accompany
 */
@Slf4j
@Tag(name = "订单管理", description = "订单管理接口")
@RestController("adminOrderController")
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController extends BaseController {

    private final OrderService orderService;

    @Operation(summary = "订单分页列表")
    @GetMapping("/list")
    public TableDataInfo list(@Validated OrderQuery query) {
        log.info("查询订单列表，入参：{}", query);
        IPage<OrderVO> page = orderService.page(query);
        TableDataInfo data = getDataTable(page.getRecords());
        data.setTotal(page.getTotal());
        return data;
    }

    @Operation(summary = "查询订单详情")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@Parameter(description = "订单ID") @PathVariable Long id) {
        log.info("查询订单详情，id：{}", id);
        return success(orderService.getDetail(new ScopedIdQuery(id)));
    }
}
