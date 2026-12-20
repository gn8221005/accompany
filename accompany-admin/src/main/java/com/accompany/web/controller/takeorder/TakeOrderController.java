package com.accompany.web.controller.takeorder;

import com.accompany.business.takeorder.domain.dto.TakeOrderQuery;
import com.accompany.business.takeorder.domain.vo.TakeOrderVO;
import com.accompany.business.takeorder.service.TakeOrderService;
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
 * 接单管理
 *
 * @author accompany
 */
@Slf4j
@Tag(name = "接单管理", description = "接单管理接口")
@RestController("adminTakeOrderController")
@RequestMapping("/take-order")
@RequiredArgsConstructor
public class TakeOrderController extends BaseController {

    private final TakeOrderService takeOrderService;

    @Operation(summary = "接单分页列表")
    @GetMapping("/list")
    public TableDataInfo list(@Validated TakeOrderQuery query) {
        log.info("查询接单列表，入参：{}", query);
        IPage<TakeOrderVO> page = takeOrderService.page(query);
        TableDataInfo data = getDataTable(page.getRecords());
        data.setTotal(page.getTotal());
        return data;
    }

    @Operation(summary = "查询接单详情")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@Parameter(description = "接单ID") @PathVariable Long id) {
        log.info("查询接单详情，id：{}", id);
        return success(takeOrderService.getDetail(new ScopedIdQuery(id)));
    }
}
