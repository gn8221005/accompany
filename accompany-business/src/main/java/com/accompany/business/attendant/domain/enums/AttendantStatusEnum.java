package com.accompany.business.attendant.domain.enums;

import com.accompany.common.enums.CodeEnum;
import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

/**
 * 陪诊师账号状态，数据库保存数字。
 *
 * @author accompany
 */
@Getter
@Schema(description = "陪诊师账号状态")
public enum AttendantStatusEnum implements CodeEnum {

    ENABLED(0, "启用"),
    DISABLED(1, "禁用");

    @EnumValue
    private final Integer code;

    private final String label;

    AttendantStatusEnum(Integer code, String label) {
        this.code = code;
        this.label = label;
    }

    @JsonValue
    public Integer getCode() {
        return code;
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AttendantStatusEnum fromCode(Integer code) {
        return CodeEnum.fromCode(AttendantStatusEnum.class, code);
    }
}
