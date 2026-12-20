package com.accompany.business.attendantapply.domain.enums;

import com.accompany.common.enums.CodeEnum;
import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

/**
 * 陪诊师申请状态，数据库保存数字。
 *
 * @author accompany
 */
@Getter
@Schema(description = "陪诊师申请状态")
public enum ApplyStatusEnum implements CodeEnum {

    PENDING(0, "待审核"),
    APPROVED(1, "已通过"),
    REJECTED(2, "已拒绝");

    @EnumValue
    private final Integer code;

    private final String label;

    ApplyStatusEnum(Integer code, String label) {
        this.code = code;
        this.label = label;
    }

    @JsonValue
    public Integer getCode() {
        return code;
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ApplyStatusEnum fromCode(Integer code) {
        return CodeEnum.fromCode(ApplyStatusEnum.class, code);
    }
}
