package com.accompany.web.controller.region;

import com.accompany.business.region.domain.dto.RegionDTO;
import com.accompany.business.region.domain.dto.RegionSortDTO;
import com.accompany.business.region.domain.vo.RegionVO;
import com.accompany.business.region.service.RegionService;
import com.accompany.common.annotation.Log;
import com.accompany.common.core.controller.BaseController;
import com.accompany.common.core.domain.AjaxResult;
import com.accompany.common.core.domain.TreeSelect;
import com.accompany.common.core.domain.entity.SysDept;
import com.accompany.common.enums.BusinessType;
import com.accompany.common.exception.ServiceException;
import com.accompany.common.utils.SecurityUtils;
import com.accompany.system.service.ISysDeptService;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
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
@RestController("adminRegionController")
@RequestMapping("/region")
@RequiredArgsConstructor
public class RegionController extends BaseController {

    private final RegionService regionService;

    private final ISysDeptService deptService;

    @PreAuthorize("@ss.hasPermi('region:list')")
    @GetMapping("/tree")
    public AjaxResult tree() {
        return success(regionService.tree(accessibleDeptIds()));
    }

    @PreAuthorize("@ss.hasPermi('region:list')")
    @GetMapping("/list")
    public AjaxResult list(@RequestParam(required = false) String keyword) {
        return success(regionService.list(keyword, accessibleDeptIds()));
    }

    @PreAuthorize("@ss.hasPermi('region:query')")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable Long id) {
        return success(checkRegionScope(id));
    }

    @PreAuthorize("@ss.hasPermi('region:add')")
    @Log(title = "地区管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody RegionDTO dto) {
        if (dto.getParentId() != 0L) {
            checkRegionScope(dto.getParentId());
        }
        validateDept(dto.getDeptId());
        regionService.insert(dto);
        return success();
    }

    @PreAuthorize("@ss.hasPermi('region:edit')")
    @Log(title = "地区管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{id}")
    public AjaxResult edit(@PathVariable Long id, @Validated @RequestBody RegionDTO dto) {
        checkRegionScope(id);
        if (dto.getParentId() != 0L) {
            checkRegionScope(dto.getParentId());
        }
        validateDept(dto.getDeptId());
        regionService.update(id, dto);
        return success();
    }

    @PreAuthorize("@ss.hasPermi('region:edit')")
    @Log(title = "保存地区排序", businessType = BusinessType.UPDATE)
    @PutMapping("/sort")
    public AjaxResult updateSort(@Validated @RequestBody RegionSortDTO dto) {
        dto.getItems().forEach(item -> checkRegionScope(item.getId()));
        regionService.updateSort(dto);
        return success();
    }

    @PreAuthorize("@ss.hasPermi('region:remove')")
    @Log(title = "地区管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public AjaxResult remove(@PathVariable Long id) {
        checkRegionScope(id);
        regionService.remove(id);
        return success();
    }

    @PreAuthorize("@ss.hasAnyPermi('region:add,region:edit')")
    @GetMapping("/dept-tree")
    public AjaxResult deptTree() {
        return success(stringDeptIds(deptService.selectDeptTreeList(new SysDept())));
    }

    private List<Long> accessibleDeptIds() {
        if (SecurityUtils.isAdmin(SecurityUtils.getUserId())) {
            return null;
        }
        return deptService.selectDeptList(new SysDept()).stream()
                .map(SysDept::getDeptId)
                .toList();
    }

    private void validateDept(Long deptId) {
        deptService.checkDeptDataScope(deptId);
        SysDept dept = deptService.selectDeptById(deptId);
        if (dept == null || "2".equals(dept.getDelFlag())) {
            throw new ServiceException("归属部门不存在或已被删除");
        }
    }

    private RegionVO checkRegionScope(Long id) {
        RegionVO region = regionService.get(id);
        if (region == null) {
            throw new ServiceException("地区不存在或已被删除");
        }
        if (region.getDeptId() != null) {
            deptService.checkDeptDataScope(region.getDeptId());
        }
        return region;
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
