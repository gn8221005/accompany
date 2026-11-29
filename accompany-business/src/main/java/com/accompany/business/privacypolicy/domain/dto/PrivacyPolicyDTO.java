package com.accompany.business.privacypolicy.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 隐私政策/用户协议新增修改入参
 *
 * @author accompany
 */
@Data
@Schema(description = "隐私政策/用户协议新增修改入参")
public class PrivacyPolicyDTO {

    @Schema(description = "标题")
    @NotBlank(message = "请输入标题")
    @Size(max = 255, message = "标题不能超过255个字符")
    private String title;

    @Schema(description = "Markdown内容")
    @NotBlank(message = "请输入协议内容")
    private String content;

    @Schema(description = "所属端：1用户端，2陪诊端")
    @NotNull(message = "请选择所属端")
    @Min(value = 1, message = "所属端不正确")
    @Max(value = 2, message = "所属端不正确")
    private Integer belongTo;

    @Schema(description = "协议类型：1用户协议，2隐私协议")
    @NotNull(message = "请选择协议类型")
    @Min(value = 1, message = "协议类型不正确")
    @Max(value = 2, message = "协议类型不正确")
    private Integer protocolType;
}
