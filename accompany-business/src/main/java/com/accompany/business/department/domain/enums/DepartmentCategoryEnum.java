package com.accompany.business.department.domain.enums;

import com.accompany.common.enums.CodeEnum;
import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

/**
 * 科室大类，数据库保存数字。
 *
 * @author accompany
 */
@Getter
@Schema(description = "科室大类")
public enum DepartmentCategoryEnum implements CodeEnum {

    INTERNAL(1, "内科"),
    SURGERY(2, "外科"),
    OBSTETRICS_GYNECOLOGY(3, "妇产科"),
    PEDIATRICS(4, "儿科"),
    SENSORY(5, "五官科"),
    DERMATOLOGY_AESTHETICS(6, "皮肤与医美"),
    ONCOLOGY(7, "肿瘤科"),
    PSYCHIATRY_PSYCHOLOGY(8, "精神心理科"),
    TCM_REHAB(9, "中医与康复"),
    OTHER(10, "其他临床与检查");

    @EnumValue
    private final Integer code;

    private final String label;

    DepartmentCategoryEnum(Integer code, String label) {
        this.code = code;
        this.label = label;
    }

    @JsonValue
    public Integer getCode() {
        return code;
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static DepartmentCategoryEnum fromCode(Integer code) {
        return CodeEnum.fromCode(DepartmentCategoryEnum.class, code);
    }
}
