package com.banking.dashboard.bo;

import java.math.BigDecimal;

public record LoanRiskSummaryBo(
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
