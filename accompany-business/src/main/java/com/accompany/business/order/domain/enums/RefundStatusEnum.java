package com.accompany.business.order.domain.enums;

import com.accompany.common.enums.CodeEnum;
import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

/**
 * 退款状态，数据库保存数字。
 *
 * @author accompany
 */
@Getter
@Schema(description = "退款状态")
public enum RefundStatusEnum implements CodeEnum {

    SUCCESS(0, "退款成功"),
    CLOSED(1, "关闭退款"),
    REFUNDING(2, "退款中"),
    ERROR(3, "退款异常"),
    UNKNOWN(4, "未知状态");

    @EnumValue
    private final Integer code;

    private final String label;

    RefundStatusEnum(Integer code, String label) {
        this.code = code;
        this.label = label;
    }

    @JsonValue
    public Integer getCode() {
        return code;
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RefundStatusEnum fromCode(Integer code) {
        return CodeEnum.fromCode(RefundStatusEnum.class, code);
    }
}
