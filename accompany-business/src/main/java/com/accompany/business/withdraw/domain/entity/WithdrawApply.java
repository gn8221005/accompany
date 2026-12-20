package com.accompany.business.withdraw.domain.entity;

import com.accompany.business.withdraw.domain.enums.WithdrawStatusEnum;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 提现申请
 *
 * @author accompany
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("withdraw_apply")
public class WithdrawApply implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long accompanyingMedicalAttendantId;

    private Integer amount;

    private Integer withdrawFee;

    private WithdrawStatusEnum status;

    private String wxAccount;

    private String result;

    private Long deptId;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private Integer deleted;
}
