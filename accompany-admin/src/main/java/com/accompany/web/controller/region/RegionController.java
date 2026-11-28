package com.accompany.web.controller.region;

import com.accompany.business.region.domain.dto.RegionDTO;
import com.accompany.business.region.domain.dto.RegionQuery;
import com.accompany.business.region.domain.dto.RegionSortDTO;
import com.accompany.business.region.service.RegionService;
import com.accompany.common.annotation.Log;
import com.accompany.common.core.controller.BaseController;
import com.accompany.common.core.domain.AjaxResult;
import com.accompany.common.core.domain.TreeSelect;
import com.accompany.common.core.domain.entity.SysDept;
import com.accompany.common.enums.BusinessType;
import com.accompany.system.service.ISysDeptService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 地区管理
 *
 * @author accompany
 */
@Slf4j
@Tag(name = "地区管理", description = "地区管理接口")
@RestController("adminRegionController")
@RequestMapping("/region")
@RequiredArgsConstructor
public class RegionController extends BaseController {

    private final RegionService regionService;

    private final ISysDeptService deptService;

    @Operation(summary = "查询地区树")
    @GetMapping("/tree")
    public AjaxResult tree() {
        log.info("查询地区树");
        return success(regionService.tree(new RegionQuery()));
    }

    @Operation(summary = "查询地区列表")
    @GetMapping("/list")
    public AjaxResult list(@Parameter(description = "地区名称或代码") @RequestParam(required = false) String keyword) {
        log.info("查询地区列表，keyword：{}", keyword);
        RegionQuery query = new RegionQuery();
        query.setKeyword(keyword);
        return success(regionService.list(query));
    }

    @Operation(summary = "查询地区详情")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@Parameter(description = "地区ID") @PathVariable Long id) {
        log.info("查询地区详情，id：{}", id);
        return success(regionService.get(id));
    }

    @Operation(summary = "新增地区")
    @Log(title = "地区管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody RegionDTO dto) {
        log.info("新增地区，入参：{}", dto);
        regionService.insert(dto);
        return success();
    }

    @Operation(summary = "修改地区")
    @Log(title = "地区管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{id}")
    public AjaxResult edit(@Parameter(description = "地区ID") @PathVariable Long id,
                           @Validated @RequestBody RegionDTO dto) {
        log.info("修改地区，id：{}，入参：{}", id, dto);
        regionService.update(id, dto);
        return success();
    }

    @Operation(summary = "保存地区排序")
    @Log(title = "保存地区排序", businessType = BusinessType.UPDATE)
    @PutMapping("/sort")
    public AjaxResult updateSort(@Validated @RequestBody RegionSortDTO dto) {
        log.info("保存地区排序，入参：{}", dto);
        regionService.updateSort(dto);
        return success();
    }

    @Operation(summary = "删除地区")
    @Log(title = "地区管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public AjaxResult remove(@Parameter(description = "地区ID") @PathVariable Long id) {
        log.info("删除地区，id：{}", id);
        regionService.remove(id);
        return success();
    }

    @Operation(summary = "查询地区归属部门树")
    @GetMapping("/dept-tree")
    public AjaxResult deptTree() {
        log.info("查询地区归属部门树");
        return success(stringDeptIds(deptService.selectDeptTreeList(new SysDept())));
    }

    private List<Map<String, Object>> stringDeptIds(List<TreeSelect> tree) {
        return tree.stream().map(item -> {
            Map<String, Object> node = new LinkedHashMap<>();
            node.put("id", item.getId().toString());
            node.put("label", item.getLabel());
            node.put("disabled", item.isDisabled());
            if (item.getChildren() != null && !item.getChildren().isEmpty()) {
                node.put("children", stringDeptIds(item.getChildren()));
            }
            return node;
        }).collect(Collectors.toList());
    }
}
