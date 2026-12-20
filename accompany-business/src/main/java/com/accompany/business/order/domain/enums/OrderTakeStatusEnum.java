package com.accompany.business.order.domain.enums;

import com.accompany.common.enums.CodeEnum;
import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

/**
 * 接单状态，数据库保存数字。
 *
 * @author accompany
 */
@Getter
@Schema(description = "接单状态")
public enum OrderTakeStatusEnum implements CodeEnum {

    NOT_TAKEN(0, "未接单"),
    TAKEN(1, "已接单");

    @EnumValue
    private final Integer code;

    private final String label;

    OrderTakeStatusEnum(Integer code, String label) {
        this.code = code;
        this.label = label;
    }

    @JsonValue
    public Integer getCode() {
        return code;
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static OrderTakeStatusEnum fromCode(Integer code) {
        return CodeEnum.fromCode(OrderTakeStatusEnum.class, code);
    }
}
