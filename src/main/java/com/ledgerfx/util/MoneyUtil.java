package com.ledgerfx.util;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Objects;

public class MoneyUtil {

    private static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("#,##0.00");
    private static final NumberFormat CURRENCY_FORMAT = NumberFormat.getCurrencyInstance(Locale.CHINA);

    public static String format(BigDecimal amount) {
        if (amount == null) {
            return "0.00";
        }
        return DECIMAL_FORMAT.format(amount);
    }

    public static String formatCurrency(BigDecimal amount) {
        return CURRENCY_FORMAT.format(Objects.requireNonNullElse(amount, BigDecimal.ZERO));
    }

    public static String formatWithSign(BigDecimal amount, Integer type) {
        if (amount == null) {
            return "0.00";
        }
        String sign = type != null && type == 1 ? "+" : "-";
        return sign + DECIMAL_FORMAT.format(amount.abs());
    }

    public static BigDecimal parse(String amountStr) {
        try {
            if (amountStr == null || amountStr.trim().isEmpty()) {
                return BigDecimal.ZERO;
            }
            // 移除千位分隔符
            String cleanStr = amountStr.replaceAll(",", "");
            return new BigDecimal(cleanStr);
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }

}
