package com.accompany.business.accountinfo.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 陪诊师账户
 *
 * @author accompany
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("account_info")
public class AccountInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long accompanyingMedicalAttendantId;

    private Integer incomeTotal;

    private Integer withdrawableBalance;

    private Integer withdrawFee;

    private Integer withdrawnBalance;

    private String wxAccount;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private Integer deleted;
}
