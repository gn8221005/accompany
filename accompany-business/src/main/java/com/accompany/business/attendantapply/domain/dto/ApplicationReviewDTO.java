package com.accompany.business.attendantapply.domain.dto;

import com.accompany.business.attendantapply.domain.enums.ApplyStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 陪诊师申请审核参数
 *
 * @author accompany
 */
@Data
@Schema(description = "陪诊师申请审核参数")
public class ApplicationReviewDTO {

    @Schema(description = "审核状态：1通过、2拒绝")
    @NotNull(message = "审核状态不能为空")
    private ApplyStatusEnum status;

    @Schema(description = "审核意见")
    @NotBlank(message = "审核意见不能为空")
    @Size(max = 255, message = "审核意见不能超过255个字符")
    private String checkOpinion;
}
