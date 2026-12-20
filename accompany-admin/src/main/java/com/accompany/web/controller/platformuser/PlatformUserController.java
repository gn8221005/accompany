package com.accompany.web.controller.platformuser;

import com.accompany.business.platformuser.domain.dto.PlatformUserDTO;
import com.accompany.business.platformuser.domain.dto.PlatformUserQuery;
import com.accompany.business.platformuser.domain.vo.PlatformUserVO;
import com.accompany.business.platformuser.service.PlatformUserService;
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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 平台用户管理
 *
 * @author accompany
 */
@Slf4j
@Tag(name = "平台用户管理", description = "平台用户管理接口")
@RestController("adminPlatformUserController")
@RequestMapping("/platform-user")
@RequiredArgsConstructor
public class PlatformUserController extends BaseController {

    private final PlatformUserService platformUserService;

    @Operation(summary = "平台用户分页列表")
    @PreAuthorize("@ss.hasPermi('platformUser:list')")
    @GetMapping("/list")
    public TableDataInfo list(@Validated PlatformUserQuery query) {
        log.info("查询平台用户列表，入参：{}", query);
        IPage<PlatformUserVO> page = platformUserService.page(query);
        TableDataInfo data = getDataTable(page.getRecords());
        data.setTotal(page.getTotal());
        return data;
    }

    @Operation(summary = "查询平台用户编辑资料")
    @PreAuthorize("@ss.hasPermi('platformUser:list')")
    @GetMapping("/update-info/{id}")
    public AjaxResult getUpdateInfo(@Parameter(description = "用户ID") @PathVariable Long id) {
        log.info("查询平台用户编辑资料，id：{}", id);
        return success(platformUserService.getUpdateInfo(id));
    }

    @Operation(summary = "查询平台用户详情")
    @PreAuthorize("@ss.hasPermi('platformUser:list')")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@Parameter(description = "用户ID") @PathVariable Long id) {
        log.info("查询平台用户详情，id：{}", id);
        return success(platformUserService.getDetail(id));
    }

    @Operation(summary = "查询用户最近订单")
    @PreAuthorize("@ss.hasPermi('platformUser:list')")
    @GetMapping("/{id}/recent-orders")
    public AjaxResult getRecentOrders(@Parameter(description = "用户ID") @PathVariable Long id) {
        log.info("查询用户最近订单，id：{}", id);
        return success(platformUserService.listRecentOrders(id));
    }

    @Operation(summary = "修改平台用户资料")
    @PreAuthorize("@ss.hasRole('platform')")
    @Log(title = "平台用户管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{id}")
    public AjaxResult edit(@Parameter(description = "用户ID") @PathVariable Long id,
                           @Validated @RequestBody PlatformUserDTO dto) {
        log.info("修改平台用户资料，id：{}，入参：{}", id, dto);
        platformUserService.update(id, dto);
        return success();
    }

    @Operation(summary = "删除平台用户")
    @PreAuthorize("@ss.hasRole('platform')")
    @Log(title = "平台用户管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public AjaxResult remove(@Parameter(description = "用户ID") @PathVariable Long id) {
        log.info("删除平台用户，id：{}", id);
        platformUserService.remove(id);
        return success();
    }
}
