package com.ledgerfx.util;

import org.springframework.util.StringUtils;

import java.util.regex.Pattern;

public class ValidationUtil {

    // 用户名正则：3-20位字母、数字、下划线
    private static final Pattern USERNAME_PATTERN = Pattern.compile("^[a-zA-Z0-9_]{3,20}$");

    // 密码正则：至少6位，包含字母和数字
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^(?=.*[A-Za-z])(?=.*\\d).{6,}$");

    // 邮箱正则
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

    // 手机号正则（中国）
    private static final Pattern PHONE_PATTERN = Pattern.compile("^1[3-9]\\d{9}$");

    public static boolean isValidUsername(String username) {
        return StringUtils.hasText(username) && USERNAME_PATTERN.matcher(username).matches();
    }

    public static boolean isValidPassword(String password) {
        return StringUtils.hasText(password) && PASSWORD_PATTERN.matcher(password).matches();
    }

    public static boolean isValidEmail(String email) {
        if (!StringUtils.hasText(email)) {
            return true; // 邮箱可选
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean isValidPhone(String phone) {
        if (!StringUtils.hasText(phone)) {
            return true; // 手机号可选
        }
        return PHONE_PATTERN.matcher(phone).matches();
    }

    public static String validateUserRegistration(String username, String password,
                                                  String email, String phone) {
        if (!isValidUsername(username)) {
            return "用户名格式不正确，应为3-20位字母、数字或下划线";
        }

        if (!isValidPassword(password)) {
            return "密码格式不正确，至少6位且包含字母和数字";
        }

        if (!isValidEmail(email)) {
            return "邮箱格式不正确";
        }

        if (!isValidPhone(phone)) {
            return "手机号格式不正确";
        }

        return null;
    }

}
