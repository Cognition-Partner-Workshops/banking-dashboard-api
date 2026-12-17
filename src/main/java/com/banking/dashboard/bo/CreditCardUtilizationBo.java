package com.banking.dashboard.bo;

import java.math.BigDecimal;

public record CreditCardUtilizationBo(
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
