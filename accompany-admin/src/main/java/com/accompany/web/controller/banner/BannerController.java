package com.accompany.web.controller.banner;

import com.accompany.business.banner.domain.dto.BannerDTO;
import com.accompany.business.banner.domain.dto.BannerQuery;
import com.accompany.business.banner.domain.vo.BannerVO;
import com.accompany.business.banner.service.BannerService;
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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 轮播图管理
 *
 * @author accompany
 */
@Slf4j
@Tag(name = "轮播图管理", description = "轮播图管理接口")
@RestController
@RequestMapping("/banner")
@RequiredArgsConstructor
public class BannerController extends BaseController {

    private final BannerService bannerService;

    @Operation(summary = "轮播图分页列表")
    @GetMapping("/list")
    public TableDataInfo list(@Validated BannerQuery query) {
        log.info("查询轮播图列表，入参：{}", query);
        IPage<BannerVO> page = bannerService.page(query);
        TableDataInfo data = getDataTable(page.getRecords());
        data.setTotal(page.getTotal());
        return data;
    }

    @Operation(summary = "查询轮播图详情")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@Parameter(description = "轮播图ID") @PathVariable Long id) {
        log.info("查询轮播图详情，id：{}", id);
        return success(bannerService.get(id));
    }

    @Operation(summary = "新增轮播图")
    @Log(title = "轮播图管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody BannerDTO dto) {
        log.info("新增轮播图，入参：{}", dto);
        bannerService.insert(dto);
        return success();
    }

    @Operation(summary = "修改轮播图")
    @Log(title = "轮播图管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{id}")
    public AjaxResult edit(@Parameter(description = "轮播图ID") @PathVariable Long id,
                           @Validated @RequestBody BannerDTO dto) {
        log.info("修改轮播图，id：{}，入参：{}", id, dto);
        bannerService.update(id, dto);
        return success();
    }

    @Operation(summary = "启用/禁用轮播图")
    @Log(title = "轮播图管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{id}/status/{status}")
    public AjaxResult changeStatus(@Parameter(description = "轮播图ID") @PathVariable Long id,
                                   @Parameter(description = "状态：0禁用，1启用") @PathVariable Integer status) {
        log.info("启用/禁用轮播图，id：{}，status：{}", id, status);
        bannerService.changeStatus(id, status);
        return success();
    }

    @Operation(summary = "开启/关闭有效期内自动启用")
    @Log(title = "轮播图管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{id}/auto-enable/{autoEnable}")
    public AjaxResult autoEnable(@Parameter(description = "轮播图ID") @PathVariable Long id,
                                 @Parameter(description = "自动启用：0是，1否") @PathVariable Integer autoEnable) {
        log.info("设置轮播图自动启用，id：{}，autoEnable：{}", id, autoEnable);
        bannerService.autoEnable(id, autoEnable);
        return success();
    }

    @Operation(summary = "批量删除轮播图")
    @Log(title = "轮播图管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@Parameter(description = "轮播图ID，多个用逗号分隔") @PathVariable List<Long> ids) {
        log.info("批量删除轮播图，ids：{}", ids);
        bannerService.remove(ids);
        return success();
    }
}
