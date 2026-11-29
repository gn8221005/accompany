package com.accompany.business.item.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 服务信息新增/修改入参
 *
 * @author accompany
 */
@Data
@Schema(description = "服务信息新增/修改入参")
public class ItemDTO {

    @Schema(description = "服务名称")
    @NotBlank(message = "请输入服务名称")
    @Size(max = 255, message = "服务名称不能超过255个字符")
    private String name;

    @Schema(description = "服务图片地址")
    @NotBlank(message = "请上传服务图片")
    @Size(max = 255, message = "图片地址不能超过255个字符")
    private String avatar;

    @Schema(description = "服务描述")
    @NotBlank(message = "请输入服务描述")
    @Size(max = 5000, message = "服务描述不能超过5000个字符")
    private String description;

    @Schema(description = "预订须知ID，可为空")
    @Min(value = 1, message = "预订须知不正确")
    private Long noticeId;
}
