package com.accompany.business.withdraw.domain.dto;

import com.accompany.business.withdraw.domain.enums.WithdrawStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 提现审核参数
 *
 * @author accompany
 */
@Data
@Schema(description = "提现审核参数")
public class WithdrawReviewDTO {

    @Schema(description = "提现状态：1成功、2失败")
    @NotNull(message = "提现状态不能为空")
    private WithdrawStatusEnum status;

    @Schema(description = "结果说明")
    @NotBlank(message = "结果说明不能为空")
    @Size(max = 500, message = "结果说明不能超过500个字符")
    private String result;
}
