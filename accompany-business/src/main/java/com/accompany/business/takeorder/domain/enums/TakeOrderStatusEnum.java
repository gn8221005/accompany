package com.accompany.business.takeorder.domain.enums;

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
public enum TakeOrderStatusEnum implements CodeEnum {

    ACCEPTED(0, "已接单"),
    PENDING_SERVICE(1, "待服务"),
    COMPLETED(2, "已完成"),
    CANCELLED(3, "已取消");

    @EnumValue
    private final Integer code;

    private final String label;

    TakeOrderStatusEnum(Integer code, String label) {
        this.code = code;
        this.label = label;
    }

    @JsonValue
    public Integer getCode() {
        return code;
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TakeOrderStatusEnum fromCode(Integer code) {
        return CodeEnum.fromCode(TakeOrderStatusEnum.class, code);
    }
}
