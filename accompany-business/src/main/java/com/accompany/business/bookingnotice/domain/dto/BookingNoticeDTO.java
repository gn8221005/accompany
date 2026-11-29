package com.accompany.business.bookingnotice.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 预订须知新增/修改入参
 *
 * @author accompany
 */
@Data
@Schema(description = "预订须知新增/修改入参")
public class BookingNoticeDTO {

    @Schema(description = "预订须知名称")
    @NotBlank(message = "请输入预订须知名称")
    @Size(max = 100, message = "预订须知名称不能超过100个字符")
    private String name;

    @Schema(description = "预约时间说明")
    @NotBlank(message = "请输入预约时间")
    @Size(max = 255, message = "预约时间不能超过255个字符")
    private String appointmentTime;

    @Schema(description = "接单时间说明")
    @NotBlank(message = "请输入接单时间")
    @Size(max = 255, message = "接单时间不能超过255个字符")
    private String acceptOrderTime;

    @Schema(description = "服务说明（Markdown）")
    @NotBlank(message = "请输入服务说明")
    @Size(max = 20000, message = "服务说明不能超过20000个字符")
    private String serviceDesc;

    @Schema(description = "服务内容（Markdown）")
    @NotBlank(message = "请输入服务内容")
    @Size(max = 20000, message = "服务内容不能超过20000个字符")
    private String serviceContent;
}
