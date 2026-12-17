package com.banking.dashboard.controller;

import com.banking.dashboard.dto.ApiResponse;
import com.banking.dashboard.dto.CustomerPortfolioDto;
import com.banking.dashboard.dto.TopCustomerAumDto;
import com.banking.dashboard.service.CustomerAnalyticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@Tag(name = "Dashboard", description = "Banking analytics dashboard endpoints")
public class CustomerDashboardController {

    private final CustomerAnalyticsService customerAnalyticsService;

    public CustomerDashboardController(CustomerAnalyticsService customerAnalyticsService) {
        this.customerAnalyticsService = customerAnalyticsService;
    }

    @GetMapping("/customer-portfolio")
    @Operation(summary = "Get customer portfolio data",
               description = "Returns all rows from mv_customer_portfolio. Optionally filter by tier (PLATINUM, GOLD, SILVER, BRONZE).")
    public ResponseEntity<ApiResponse<List<CustomerPortfolioDto>>> getCustomerPortfolio(
            @Parameter(description = "Customer tier filter (PLATINUM, GOLD, SILVER, BRONZE)")
            @RequestParam(required = false) String tier) {
        List<CustomerPortfolioDto> data = customerAnalyticsService.getCustomerPortfolios(tier);
        return ResponseEntity.ok(ApiResponse.success(data, data.size()));
    }

    @GetMapping("/top-customers")
    @Operation(summary = "Get top customers by AUM",
               description = "Returns all rows from mv_top_customers_aum. Optionally filter by tier.")
    public ResponseEntity<ApiResponse<List<TopCustomerAumDto>>> getTopCustomers(
            @Parameter(description = "Customer tier filter")
            @RequestParam(required = false) String tier) {
        List<TopCustomerAumDto> data = customerAnalyticsService.getTopCustomers(tier);
        return ResponseEntity.ok(ApiResponse.success(data, data.size()));
    }
}
