package com.banking.dashboard.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MonthlyTransactionVolumeDto(
        LocalDate month,
        String channel,
        String direction,
        Long transactionCount,
        BigDecimal totalAmount,
        BigDecimal avgAmount,
        BigDecimal minAmount,
        BigDecimal maxAmount) {}
