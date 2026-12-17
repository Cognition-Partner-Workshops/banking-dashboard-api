package com.banking.dashboard.dto;

import java.math.BigDecimal;

public record LoanRiskSummaryDto(
        String loanType,
        String status,
        Long loanCount,
        BigDecimal totalPrincipal,
        BigDecimal totalOutstanding,
        BigDecimal avgInterestRatePct,
        BigDecimal avgTermMonths,
        BigDecimal avgBorrowerCreditScore,
        Integer minCreditScore,
        Integer maxCreditScore,
        BigDecimal outstandingToPrincipalPct) {}
