package com.accompany.web.controller.bookingnotice;

import com.accompany.business.bookingnotice.domain.dto.BookingNoticeDTO;
import com.accompany.business.bookingnotice.domain.dto.BookingNoticeQuery;
import com.accompany.business.bookingnotice.domain.vo.BookingNoticeVO;
import com.accompany.business.bookingnotice.service.BookingNoticeService;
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
 * 预订须知管理（平台级配置，按钮级权限）
 *
 * @author accompany
 */
@Slf4j
@Tag(name = "预订须知管理", description = "预订须知管理接口")
@RestController("adminBookingNoticeController")
@RequestMapping("/booking-notice")
@RequiredArgsConstructor
public class BookingNoticeController extends BaseController {

    private final BookingNoticeService bookingNoticeService;

    @Operation(summary = "预订须知分页列表")
    @PreAuthorize("@ss.hasPermi('bookingNotice:list')")
    @GetMapping("/list")
    public TableDataInfo list(@Validated BookingNoticeQuery query) {
        log.info("查询预订须知列表，入参：{}", query);
        IPage<BookingNoticeVO> page = bookingNoticeService.page(query);
        TableDataInfo data = getDataTable(page.getRecords());
        data.setTotal(page.getTotal());
        return data;
    }

    @Operation(summary = "预订须知选项（服务信息选择用）")
    @PreAuthorize("@ss.hasAnyPermi('item:add,item:edit')")
    @GetMapping("/options")
    public AjaxResult options() {
        log.info("查询预订须知选项");
        return success(bookingNoticeService.listOptions());
    }

    @Operation(summary = "查询预订须知详情")
    @PreAuthorize("@ss.hasPermi('bookingNotice:query')")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@Parameter(description = "预订须知ID") @PathVariable Long id) {
        log.info("查询预订须知详情，id：{}", id);
        return success(bookingNoticeService.get(id));
    }

    @Operation(summary = "新增预订须知")
    @PreAuthorize("@ss.hasPermi('bookingNotice:add')")
    @Log(title = "预订须知管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody BookingNoticeDTO dto) {
        log.info("新增预订须知，入参：{}", dto);
        bookingNoticeService.insert(dto);
        return success();
    }

    @Operation(summary = "修改预订须知")
    @PreAuthorize("@ss.hasPermi('bookingNotice:edit')")
    @Log(title = "预订须知管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{id}")
    public AjaxResult edit(@Parameter(description = "预订须知ID") @PathVariable Long id,
                           @Validated @RequestBody BookingNoticeDTO dto) {
        log.info("修改预订须知，id：{}，入参：{}", id, dto);
        bookingNoticeService.update(id, dto);
        return success();
    }

    @Operation(summary = "删除预订须知")
    @PreAuthorize("@ss.hasPermi('bookingNotice:remove')")
    @Log(title = "预订须知管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public AjaxResult remove(@Parameter(description = "预订须知ID") @PathVariable Long id) {
        log.info("删除预订须知，id：{}", id);
        bookingNoticeService.remove(id);
        return success();
    }
}
