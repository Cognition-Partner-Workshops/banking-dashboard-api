package com.banking.dashboard.controller;

import com.banking.dashboard.dto.ApiResponse;
import com.banking.dashboard.dto.MonthlyTransactionVolumeDto;
import com.banking.dashboard.service.TransactionAnalyticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@Tag(name = "Dashboard", description = "Banking analytics dashboard endpoints")
public class TransactionDashboardController {

    private final TransactionAnalyticsService transactionAnalyticsService;

    public TransactionDashboardController(TransactionAnalyticsService transactionAnalyticsService) {
        this.transactionAnalyticsService = transactionAnalyticsService;
    }

    @GetMapping("/monthly-transactions")
    @Operation(summary = "Get monthly transaction volume",
               description = "Returns all rows from mv_monthly_transaction_volume.")
    public ResponseEntity<ApiResponse<List<MonthlyTransactionVolumeDto>>> getMonthlyTransactions() {
        List<MonthlyTransactionVolumeDto> data = transactionAnalyticsService.getMonthlyTransactionVolume();
        return ResponseEntity.ok(ApiResponse.success(data, data.size()));
    }
}
