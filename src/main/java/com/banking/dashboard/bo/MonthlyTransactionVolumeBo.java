package com.banking.dashboard.bo;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MonthlyTransactionVolumeBo(
        LocalDate month,
        String channel,
        String direction,
        Long transactionCount,
        BigDecimal totalAmount,
        BigDecimal avgAmount,
        BigDecimal minAmount,
        BigDecimal maxAmount) {}
