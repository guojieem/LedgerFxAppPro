package com.ledgerfx.enums;

import lombok.Getter;

@Getter
public enum TransactionType {

    EXPENSE("支出", -1),
    INCOME("收入", 1);

    private final String label;
    private final int sign;

    TransactionType(String label, int sign) {
        this.label = label;
        this.sign = sign;
    }

}
