package com.accompany.business.order.domain.enums;

import com.accompany.common.enums.CodeEnum;
import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

/**
 * 订单状态，数据库保存数字。
 *
 * @author accompany
 */
@Getter
@Schema(description = "订单状态")
public enum OrderStatusEnum implements CodeEnum {

    PENDING_PAY(0, "待支付"),
    PENDING_SERVICE(1, "待服务"),
    COMPLETED(2, "已完成"),
    CANCELLED(3, "已取消"),
    PENDING_TAKE(4, "待接单");

    @EnumValue
    private final Integer code;

    private final String label;

    OrderStatusEnum(Integer code, String label) {
        this.code = code;
        this.label = label;
    }

    @JsonValue
    public Integer getCode() {
        return code;
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static OrderStatusEnum fromCode(Integer code) {
        return CodeEnum.fromCode(OrderStatusEnum.class, code);
    }
}
