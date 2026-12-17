package com.banking.dashboard.dto;

import java.math.BigDecimal;

public record CreditCardUtilizationDto(
        String cardType,
        Long cardCount,
        BigDecimal totalCreditLimit,
        BigDecimal totalBalance,
        BigDecimal utilizationPct,
        BigDecimal avgAprPct,
        Long totalRewardsPoints,
        BigDecimal avgBalance,
        Long nearLimitCount,
        Long zeroBalanceCount) {}
