package com.accompany.web.controller.item;

import com.accompany.business.item.domain.dto.ItemDTO;
import com.accompany.business.item.domain.dto.ItemQuery;
import com.accompany.business.item.domain.vo.ItemVO;
import com.accompany.business.item.service.ItemService;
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
 * 服务信息管理（平台级配置，按钮级权限）
 *
 * @author accompany
 */
@Slf4j
@Tag(name = "服务信息管理", description = "服务信息管理接口")
@RestController("adminItemController")
@RequestMapping("/item")
@RequiredArgsConstructor
public class ItemController extends BaseController {

    private final ItemService itemService;

    @Operation(summary = "服务信息分页列表")
    @PreAuthorize("@ss.hasPermi('item:list')")
    @GetMapping("/list")
    public TableDataInfo list(@Validated ItemQuery query) {
        log.info("查询服务信息列表，入参：{}", query);
        IPage<ItemVO> page = itemService.page(query);
        TableDataInfo data = getDataTable(page.getRecords());
        data.setTotal(page.getTotal());
        return data;
    }

    @Operation(summary = "查询服务信息详情（含预订须知）")
    @PreAuthorize("@ss.hasPermi('item:query')")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@Parameter(description = "服务信息ID") @PathVariable Long id) {
        log.info("查询服务信息详情，id：{}", id);
        return success(itemService.get(id));
    }

    @Operation(summary = "新增服务信息")
    @PreAuthorize("@ss.hasPermi('item:add')")
    @Log(title = "服务信息管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody ItemDTO dto) {
        log.info("新增服务信息，入参：{}", dto);
        itemService.insert(dto);
        return success();
    }

    @Operation(summary = "修改服务信息")
    @PreAuthorize("@ss.hasPermi('item:edit')")
    @Log(title = "服务信息管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{id}")
    public AjaxResult edit(@Parameter(description = "服务信息ID") @PathVariable Long id,
                           @Validated @RequestBody ItemDTO dto) {
        log.info("修改服务信息，id：{}，入参：{}", id, dto);
        itemService.update(id, dto);
        return success();
    }

    @Operation(summary = "删除服务信息")
    @PreAuthorize("@ss.hasPermi('item:remove')")
    @Log(title = "服务信息管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public AjaxResult remove(@Parameter(description = "服务信息ID") @PathVariable Long id) {
        log.info("删除服务信息，id：{}", id);
        itemService.remove(id);
        return success();
    }
}
