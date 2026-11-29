package com.accompany.framework.config;

import com.accompany.common.enums.CodeEnum;
import org.springframework.core.convert.converter.Converter;
import org.springframework.core.convert.converter.ConverterFactory;

/**
 * GET 查询参数数字转 {@link CodeEnum} 枚举，全局注册一次即可覆盖所有实现类。
 *
 * @author accompany
 */
public class CodeEnumConverterFactory implements ConverterFactory<String, CodeEnum> {

    @Override
    public <T extends CodeEnum> Converter<String, T> getConverter(Class<T> targetType) {
        return source -> convert(source, targetType);
    }

    private static <T extends CodeEnum> T convert(String source, Class<T> targetType) {
        if (source == null || source.isBlank()) {
            return null;
        }
        int code;
        try {
            code = Integer.parseInt(source.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("参数值不正确");
        }
        for (T constant : targetType.getEnumConstants()) {
            if (constant.getCode() == code) {
                return constant;
            }
        }
        throw new IllegalArgumentException("参数值不正确");
    }
}
