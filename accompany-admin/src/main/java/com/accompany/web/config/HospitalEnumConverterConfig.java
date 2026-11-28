package com.accompany.web.config;

import com.accompany.business.hospital.domain.enums.HospitalLevelEnum;
import com.accompany.business.hospital.domain.enums.HospitalTypeEnum;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 医院枚举查询参数转换：前端 GET 传数字，后端 Query 用枚举。
 *
 * @author accompany
 */
@Configuration
public class HospitalEnumConverterConfig implements WebMvcConfigurer {

    @Override
    public void addFormatters(FormatterRegistry registry) {
        registry.addConverter(String.class, HospitalLevelEnum.class, this::toLevel);
        registry.addConverter(String.class, HospitalTypeEnum.class, this::toType);
    }

    private HospitalLevelEnum toLevel(String source) {
        if (source == null || source.isBlank()) {
            return null;
        }
        HospitalLevelEnum value = HospitalLevelEnum.fromCode(parse(source, "医院等级不正确"));
        if (value == null) {
            throw new IllegalArgumentException("医院等级不正确");
        }
        return value;
    }

    private HospitalTypeEnum toType(String source) {
        if (source == null || source.isBlank()) {
            return null;
        }
        HospitalTypeEnum value = HospitalTypeEnum.fromCode(parse(source, "医院类型不正确"));
        if (value == null) {
            throw new IllegalArgumentException("医院类型不正确");
        }
        return value;
    }

    private Integer parse(String source, String message) {
        try {
            return Integer.valueOf(source.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(message);
        }
    }
}
