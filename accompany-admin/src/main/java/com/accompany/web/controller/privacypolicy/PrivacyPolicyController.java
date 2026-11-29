package com.accompany.web.controller.privacypolicy;

import com.accompany.business.privacypolicy.domain.dto.PrivacyPolicyDTO;
import com.accompany.business.privacypolicy.domain.dto.PrivacyPolicyQuery;
import com.accompany.business.privacypolicy.domain.vo.PrivacyPolicyVO;
import com.accompany.business.privacypolicy.service.PrivacyPolicyService;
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
 * 隐私政策/用户协议管理
 *
 * @author accompany
 */
@Slf4j
@Tag(name = "隐私政策管理", description = "隐私政策/用户协议管理接口")
@RestController
@RequestMapping("/privacy-policy")
@RequiredArgsConstructor
public class PrivacyPolicyController extends BaseController {

    private final PrivacyPolicyService privacyPolicyService;

    @Operation(summary = "隐私政策分页列表")
    @GetMapping("/list")
    public TableDataInfo list(@Validated PrivacyPolicyQuery query) {
        log.info("查询隐私政策列表，入参：{}", query);
        IPage<PrivacyPolicyVO> page = privacyPolicyService.page(query);
        TableDataInfo data = getDataTable(page.getRecords());
        data.setTotal(page.getTotal());
        return data;
    }

    @Operation(summary = "查询隐私政策详情")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@Parameter(description = "协议ID") @PathVariable Long id) {
        log.info("查询隐私政策详情，id：{}", id);
        return success(privacyPolicyService.get(id));
    }

    @Operation(summary = "新增隐私政策")
    @Log(title = "隐私政策管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody PrivacyPolicyDTO dto) {
        log.info("新增隐私政策，入参：{}", dto);
        privacyPolicyService.insert(dto);
        return success();
    }

    @Operation(summary = "修改隐私政策")
    @Log(title = "隐私政策管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{id}")
    public AjaxResult edit(@Parameter(description = "协议ID") @PathVariable Long id,
                           @Validated @RequestBody PrivacyPolicyDTO dto) {
        log.info("修改隐私政策，id：{}，入参：{}", id, dto);
        privacyPolicyService.update(id, dto);
        return success();
    }

    @Operation(summary = "批量删除隐私政策")
    @Log(title = "隐私政策管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@Parameter(description = "协议ID，多个用逗号分隔") @PathVariable List<Long> ids) {
        log.info("批量删除隐私政策，ids：{}", ids);
        privacyPolicyService.remove(ids);
        return success();
    }
}
