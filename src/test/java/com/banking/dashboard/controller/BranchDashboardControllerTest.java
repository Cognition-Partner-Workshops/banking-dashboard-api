package com.banking.dashboard.controller;

import com.banking.dashboard.dto.BranchPerformanceDto;
import com.banking.dashboard.service.BranchAnalyticsService;
import com.banking.dashboard.config.ApiUserConfig;
import com.banking.dashboard.config.SecurityConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithAnonymousUser;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BranchDashboardController.class)
@ActiveProfiles("test")
@Import({SecurityConfig.class, ApiUserConfig.class})
@WithMockUser(roles = "ANALYST")
class BranchDashboardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BranchAnalyticsService branchAnalyticsService;

    @Test
    void getBranchPerformance_returnsAllData() throws Exception {
        BranchPerformanceDto bp = new BranchPerformanceDto(1, null, "Main Branch", null, null, null,
                new BigDecimal("1000000"), null, null, null, null, null, null);

        when(branchAnalyticsService.getBranchPerformance(null)).thenReturn(List.of(bp));

        mockMvc.perform(get("/api/dashboard/branch-performance"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data", hasSize(1)))
                .andExpect(jsonPath("$.data[0].branchName", is("Main Branch")));
    }

    @Test
    void getBranchPerformance_withMinDepositsFilter() throws Exception {
        when(branchAnalyticsService.getBranchPerformance(new BigDecimal("100000")))
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/dashboard/branch-performance").param("min_deposits", "100000"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data", hasSize(0)));

        verify(branchAnalyticsService).getBranchPerformance(new BigDecimal("100000"));
    }

    @Test
    void typeMismatch_doesNotEchoInput() throws Exception {
        mockMvc.perform(get("/api/dashboard/branch-performance").param("min_deposits", "<script>x</script>"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message", is("Invalid value for parameter 'min_deposits'")));
    }
}
