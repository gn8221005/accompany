package com.accompany.business.withdraw.domain.enums;

import com.accompany.common.enums.CodeEnum;
import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

/**
 * 提现状态，数据库保存数字。
 *
 * @author accompany
 */
@Getter
@Schema(description = "提现状态")
public enum WithdrawStatusEnum implements CodeEnum {

    PROCESSING(0, "提现中"),
    SUCCESS(1, "提现成功"),
    FAILED(2, "提现失败");

    @EnumValue
    private final Integer code;

    private final String label;

    WithdrawStatusEnum(Integer code, String label) {
        this.code = code;
        this.label = label;
    }

    @JsonValue
    public Integer getCode() {
        return code;
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static WithdrawStatusEnum fromCode(Integer code) {
        return CodeEnum.fromCode(WithdrawStatusEnum.class, code);
    }
}
