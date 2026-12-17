package com.banking.dashboard.controller;

import com.banking.dashboard.dto.ApiResponse;
import com.banking.dashboard.dto.CreditCardUtilizationDto;
import com.banking.dashboard.dto.LoanRiskSummaryDto;
import com.banking.dashboard.service.CreditAnalyticsService;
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
public class CreditDashboardController {

    private final CreditAnalyticsService creditAnalyticsService;

    public CreditDashboardController(CreditAnalyticsService creditAnalyticsService) {
        this.creditAnalyticsService = creditAnalyticsService;
    }

    @GetMapping("/loan-risk")
    @Operation(summary = "Get loan risk summary",
               description = "Returns all rows from mv_loan_risk_summary.")
    public ResponseEntity<ApiResponse<List<LoanRiskSummaryDto>>> getLoanRisk() {
        List<LoanRiskSummaryDto> data = creditAnalyticsService.getLoanRiskSummary();
        return ResponseEntity.ok(ApiResponse.success(data, data.size()));
    }

    @GetMapping("/credit-card-utilization")
    @Operation(summary = "Get credit card utilization",
               description = "Returns all rows from mv_credit_card_utilization.")
    public ResponseEntity<ApiResponse<List<CreditCardUtilizationDto>>> getCreditCardUtilization() {
        List<CreditCardUtilizationDto> data = creditAnalyticsService.getCreditCardUtilization();
        return ResponseEntity.ok(ApiResponse.success(data, data.size()));
    }
}
