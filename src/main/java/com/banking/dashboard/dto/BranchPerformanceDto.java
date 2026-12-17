package com.banking.dashboard.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record BranchPerformanceDto(
        Integer branchId,
        String branchCode,
        String branchName,
        String location,
        Long totalAccounts,
        Long totalCustomers,
        BigDecimal totalDeposits,
        BigDecimal avgAccountBalance,
        Long employeeCount,
        BigDecimal totalPayroll,
        Long activeLoans,
        BigDecimal totalLoanPortfolio,
        LocalDate openedDate) {}
