package com.accompany.business.order.domain.enums;

import com.accompany.common.enums.CodeEnum;
import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

/**
 * 支付状态，数据库保存数字。
 *
 * @author accompany
 */
@Getter
@Schema(description = "支付状态")
public enum PayStatusEnum implements CodeEnum {

    UNPAID(0, "未支付"),
    PAID(1, "已支付"),
    REFUNDING(2, "退款中"),
    REFUNDED(3, "已退款"),
    CANCELLED(4, "已取消");

    @EnumValue
    private final Integer code;

    private final String label;

    PayStatusEnum(Integer code, String label) {
        this.code = code;
        this.label = label;
    }

    @JsonValue
    public Integer getCode() {
        return code;
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PayStatusEnum fromCode(Integer code) {
        return CodeEnum.fromCode(PayStatusEnum.class, code);
    }
}
