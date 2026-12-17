package com.banking.dashboard.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TopCustomerAumDto(
        Integer customerId,
        String customerName,
        Integer creditScore,
        String primaryBranch,
        BigDecimal totalDeposits,
        BigDecimal totalLoans,
        BigDecimal totalCardBalance,
        BigDecimal netPosition,
        Long accountCount,
        Long loanCount,
        Long cardCount,
        LocalDateTime customerSince,
        String tier) {}
