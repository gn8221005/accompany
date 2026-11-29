package com.accompany.common.enums;

/**
 * 以数字 code 存储和传输的业务枚举。
 * <p>
 * 实现该接口后，GET 查询参数中的数字会由全局 {@code CodeEnumConverterFactory} 自动转换为枚举；
 * JSON 请求体仍由枚举上的 {@code @JsonCreator} 处理，数据库映射由 {@code @EnumValue} 处理。
 *
 * @author accompany
 */
public interface CodeEnum {

    /**
     * 枚举对应的数字编码
     */
    Integer getCode();

    /**
     * 按数字编码查找枚举，未知编码返回 null。
     */
    static <E extends Enum<E> & CodeEnum> E fromCode(Class<E> type, Integer code) {
        if (code == null) {
            return null;
        }
        for (E constant : type.getEnumConstants()) {
            if (constant.getCode().equals(code)) {
                return constant;
            }
        }
        return null;
    }
}
