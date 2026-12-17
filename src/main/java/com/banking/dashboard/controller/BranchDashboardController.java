package com.banking.dashboard.controller;

import com.banking.dashboard.dto.ApiResponse;
import com.banking.dashboard.dto.BranchPerformanceDto;
import com.banking.dashboard.service.BranchAnalyticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@Tag(name = "Dashboard", description = "Banking analytics dashboard endpoints")
public class BranchDashboardController {

    private final BranchAnalyticsService branchAnalyticsService;

    public BranchDashboardController(BranchAnalyticsService branchAnalyticsService) {
        this.branchAnalyticsService = branchAnalyticsService;
    }

    @GetMapping("/branch-performance")
    @Operation(summary = "Get branch performance data",
               description = "Returns all rows from mv_branch_performance. Optionally filter by minimum deposits.")
    public ResponseEntity<ApiResponse<List<BranchPerformanceDto>>> getBranchPerformance(
            @Parameter(description = "Minimum total deposits filter")
            @RequestParam(name = "min_deposits", required = false) BigDecimal minDeposits) {
        List<BranchPerformanceDto> data = branchAnalyticsService.getBranchPerformance(minDeposits);
        return ResponseEntity.ok(ApiResponse.success(data, data.size()));
    }
}
