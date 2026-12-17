package com.banking.dashboard.controller;

import com.banking.dashboard.dto.CreditCardUtilizationDto;
import com.banking.dashboard.dto.LoanRiskSummaryDto;
import com.banking.dashboard.service.CreditAnalyticsService;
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

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CreditDashboardController.class)
@ActiveProfiles("test")
@Import({SecurityConfig.class, ApiUserConfig.class})
@WithMockUser(roles = "ANALYST")
class CreditDashboardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CreditAnalyticsService creditAnalyticsService;

    @Test
    void getLoanRisk_returnsData() throws Exception {
        LoanRiskSummaryDto lr = new LoanRiskSummaryDto("MORTGAGE", "ACTIVE", 50L, null, null, null,
                null, null, null, null, null);

        when(creditAnalyticsService.getLoanRiskSummary()).thenReturn(List.of(lr));

        mockMvc.perform(get("/api/dashboard/loan-risk"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data", hasSize(1)))
                .andExpect(jsonPath("$.data[0].loanType", is("MORTGAGE")));
    }

    @Test
    void getCreditCardUtilization_returnsData() throws Exception {
        CreditCardUtilizationDto ccu = new CreditCardUtilizationDto("VISA", 100L, null, null, null,
                null, null, null, null, null);

        when(creditAnalyticsService.getCreditCardUtilization()).thenReturn(List.of(ccu));

        mockMvc.perform(get("/api/dashboard/credit-card-utilization"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data", hasSize(1)))
                .andExpect(jsonPath("$.data[0].cardType", is("VISA")));
    }
}
