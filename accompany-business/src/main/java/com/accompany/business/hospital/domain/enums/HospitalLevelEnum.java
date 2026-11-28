package com.accompany.business.hospital.domain.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Arrays;
import lombok.Getter;

/**
 * 医院等级，数据库保存数字。
 *
 * @author accompany
 */
@Getter
@Schema(description = "医院等级")
public enum HospitalLevelEnum {

    THREE_A(0, "三甲"),
    THREE_B(1, "三乙"),
    THREE_C(2, "三丙"),
    TWO_A(3, "二甲"),
    TWO_B(4, "二乙"),
    TWO_C(5, "二丙"),
    ONE_A(6, "一甲"),
    ONE_B(7, "一乙"),
    ONE_C(8, "一丙");

    @EnumValue
    private final Integer code;

    private final String label;

    HospitalLevelEnum(Integer code, String label) {
        this.code = code;
        this.label = label;
    }

    @JsonValue
    public Integer getCode() {
        return code;
    }

    /**
     * 前端传入数字时转换为枚举，未知数字返回 null 交给字段校验处理。
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static HospitalLevelEnum fromCode(Integer code) {
        if (code == null) {
            return null;
        }
        return Arrays.stream(values())
                .filter(item -> item.code.equals(code))
                .findFirst()
                .orElse(null);
    }
}
