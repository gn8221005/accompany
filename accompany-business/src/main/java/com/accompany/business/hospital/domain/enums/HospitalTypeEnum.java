package com.accompany.business.hospital.domain.enums;

import com.accompany.common.enums.CodeEnum;
import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

/**
 * 医院类型，数据库保存数字。
 *
 * @author accompany
 */
@Getter
@Schema(description = "医院类型")
public enum HospitalTypeEnum implements CodeEnum {

    GENERAL(0, "综合医院"),
    SPECIALIZED(1, "专科医院");

    @EnumValue
    private final Integer code;

    private final String label;

    HospitalTypeEnum(Integer code, String label) {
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
    public static HospitalTypeEnum fromCode(Integer code) {
        return CodeEnum.fromCode(HospitalTypeEnum.class, code);
    }
}
