package com.ledgerfx.util;

import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

/**
 * description: 密码工具类
 *
 * @author <a href="https://acowbo.fun">acowbo</a>
 * @version 1.0
 * @since 2025/3/25
 */
public class SecurityUtil {
    // 盐值
    private static final String SALT = "PersonalAccount2024!@#";

    /**
     * 加密密码
     */
    public static String encryptPassword(String password) {
        String str = password + SALT;
        return DigestUtils.md5DigestAsHex(str.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 验证密码
     */
    public static boolean checkPassword(String inputPassword, String encryptedPassword) {
        String encryptedInput = encryptPassword(inputPassword);
        return encryptedInput.equals(encryptedPassword);
    }

    /**
     * Base64编码
     */
    public static String encodeBase64(String str) {
        return Base64.getEncoder().encodeToString(str.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Base64解码
     */
    public static String decodeBase64(String encodedStr) {
        byte[] decodedBytes = Base64.getDecoder().decode(encodedStr);
        return new String(decodedBytes, StandardCharsets.UTF_8);
    }
}