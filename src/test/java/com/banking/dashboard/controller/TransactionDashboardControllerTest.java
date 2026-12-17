package com.banking.dashboard.controller;

import com.banking.dashboard.service.TransactionAnalyticsService;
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

import java.util.Collections;

import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TransactionDashboardController.class)
@ActiveProfiles("test")
@Import({SecurityConfig.class, ApiUserConfig.class})
@WithMockUser(roles = "ANALYST")
class TransactionDashboardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TransactionAnalyticsService transactionAnalyticsService;

    @Test
    void getMonthlyTransactions_returnsData() throws Exception {
        when(transactionAnalyticsService.getMonthlyTransactionVolume()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/dashboard/monthly-transactions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)));
    }

    @Test
    void unexpectedException_returnsGenericMessageWithoutDetails() throws Exception {
        when(transactionAnalyticsService.getMonthlyTransactionVolume())
                .thenThrow(new RuntimeException("relation banking.mv_secret does not exist"));

        mockMvc.perform(get("/api/dashboard/monthly-transactions"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.success", is(false)))
                .andExpect(jsonPath("$.message", is("An unexpected error occurred")));
    }
}
