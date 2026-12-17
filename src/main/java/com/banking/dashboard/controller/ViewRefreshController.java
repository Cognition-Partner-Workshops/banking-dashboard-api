package com.banking.dashboard.controller;

import com.banking.dashboard.dto.ApiResponse;
import com.banking.dashboard.exception.RefreshInProgressException;
import com.banking.dashboard.service.ViewRefreshService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@Tag(name = "Dashboard", description = "Banking analytics dashboard endpoints")
public class ViewRefreshController {

    private static final Logger log = LoggerFactory.getLogger(ViewRefreshController.class);

    private final ViewRefreshService viewRefreshService;

    public ViewRefreshController(ViewRefreshService viewRefreshService) {
        this.viewRefreshService = viewRefreshService;
    }

    @PostMapping("/refresh-views")
    @Operation(summary = "Refresh all materialized views",
               description = "Calls banking.refresh_all_views() to refresh all materialized views. Requires the ADMIN role; returns 409 while a refresh is already running.")
    public ResponseEntity<ApiResponse<Void>> refreshViews() {
        try {
            viewRefreshService.refreshAllViews();
            return ResponseEntity.ok(ApiResponse.success("All materialized views refreshed successfully"));
        } catch (RefreshInProgressException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            log.error("Failed to refresh materialized views", e);
            return ResponseEntity.internalServerError()
                    .body(ApiResponse.error("Failed to refresh views"));
        }
    }
}
