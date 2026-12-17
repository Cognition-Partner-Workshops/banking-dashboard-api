package com.banking.dashboard.service;

import com.banking.dashboard.exception.InvalidRequestException;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Locale;
import java.util.stream.Collectors;

public enum CustomerTier {
    PLATINUM(new BigDecimal("500000")),
    GOLD(new BigDecimal("250000")),
    SILVER(new BigDecimal("100000")),
    BRONZE(new BigDecimal("50000"));

    private static final String ALLOWED_VALUES = Arrays.stream(values())
            .map(Enum::name)
            .collect(Collectors.joining(", "));

    private final BigDecimal minimumDepositBalance;

    CustomerTier(BigDecimal minimumDepositBalance) {
        this.minimumDepositBalance = minimumDepositBalance;
    }

    public static CustomerTier fromParameter(String value) {
        String normalized = value.trim().toUpperCase(Locale.ROOT);
        return Arrays.stream(values())
                .filter(tier -> tier.name().equals(normalized))
                .findFirst()
                .orElseThrow(() -> new InvalidRequestException("Invalid tier; expected one of " + ALLOWED_VALUES));
    }

    public boolean includesDepositBalance(BigDecimal depositBalance) {
        return depositBalance != null && depositBalance.compareTo(minimumDepositBalance) >= 0;
    }
}
