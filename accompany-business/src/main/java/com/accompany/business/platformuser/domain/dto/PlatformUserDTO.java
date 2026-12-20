package com.accompany.business.platformuser.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 平台用户资料修改参数
 *
 * @author accompany
 */
@Data
@Schema(description = "平台用户资料修改参数")
public class PlatformUserDTO {

    @Schema(description = "头像地址")
    @NotBlank(message = "头像不能为空")
    @Size(max = 255, message = "头像地址不能超过255个字符")
    private String avatar;

    @Schema(description = "用户名")
    @NotBlank(message = "用户名不能为空")
    @Size(max = 255, message = "用户名不能超过255个字符")
    private String username;
}
