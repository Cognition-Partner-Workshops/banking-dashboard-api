package com.banking.dashboard.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CustomerPortfolioDto(
        Integer customerId,
        String customerName,
        String email,
        String location,
        Integer creditScore,
        Long totalAccounts,
        BigDecimal checkingBalance,
        BigDecimal savingsBalance,
        BigDecimal investmentBalance,
        BigDecimal totalDepositBalance,
        BigDecimal totalLoanBalance,
        BigDecimal totalCardBalance,
        LocalDateTime customerSince) {}
