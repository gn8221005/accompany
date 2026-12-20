package com.accompany.business.withdraw.domain.vo;

import com.accompany.business.withdraw.domain.enums.WithdrawStatusEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 管理端提现列表项
 *
 * @author accompany
 */
@Data
@Schema(description = "管理端提现列表项")
public class WithdrawVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "提现ID")
    private Long id;

    @Schema(description = "陪诊师姓名")
    private String attendantName;

    @Schema(description = "陪诊师头像")
    private String attendantAvatar;

    @Schema(description = "提现金额（分）")
    private Integer amount;

    @Schema(description = "提现手续费（分）")
    private Integer withdrawFee;

    @Schema(description = "提现状态")
    private WithdrawStatusEnum status;

    @Schema(description = "结果说明")
    private String result;

    @Schema(description = "提现时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
}
