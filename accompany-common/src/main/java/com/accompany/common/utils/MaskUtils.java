package com.accompany.common.utils;

/**
 * 展示用脱敏工具。
 *
 * @author accompany
 */
public class MaskUtils {

    private MaskUtils() {
    }

    /**
     * 手机号保留前3位和后4位。
     */
    public static String phone(String phone) {
        if (StringUtils.isBlank(phone)) {
            return StringUtils.EMPTY;
        }
        if (phone.length() < 11) {
            return phone;
        }
        return phone.substring(0, 3) + "****" + phone.substring(phone.length() - 4);
    }

    /**
     * 身份证号保留前6位和后4位。
     */
    public static String idCard(String idCard) {
        if (StringUtils.isBlank(idCard)) {
            return StringUtils.EMPTY;
        }
        if (idCard.length() < 15) {
            return idCard;
        }
        return idCard.substring(0, 6) + "********" + idCard.substring(idCard.length() - 4);
    }
}
