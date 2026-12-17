package com.banking.dashboard.bo;

import java.math.BigDecimal;
import java.time.LocalDate;

public record BranchPerformanceBo(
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
