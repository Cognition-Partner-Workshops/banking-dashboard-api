package com.banking.dashboard.controller;

import com.banking.dashboard.entity.CustomerPortfolio;
import com.banking.dashboard.entity.TopCustomerAum;
import com.banking.dashboard.exception.InvalidRequestException;
import com.banking.dashboard.service.CustomerAnalyticsService;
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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CustomerDashboardController.class)
@ActiveProfiles("test")
@Import({SecurityConfig.class, ApiUserConfig.class})
@WithMockUser(roles = "ANALYST")
class CustomerDashboardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CustomerAnalyticsService customerAnalyticsService;

    @Test
    void getCustomerPortfolio_returnsAllData() throws Exception {
        CustomerPortfolio cp = new CustomerPortfolio();
        cp.setCustomerId(1);
        cp.setCustomerName("John Doe");
        cp.setEmail("john@example.com");
        cp.setTotalDepositBalance(new BigDecimal("50000"));

        when(customerAnalyticsService.getCustomerPortfolios(null)).thenReturn(List.of(cp));

        mockMvc.perform(get("/api/dashboard/customer-portfolio"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data", hasSize(1)))
                .andExpect(jsonPath("$.data[0].customerName", is("John Doe")))
                .andExpect(jsonPath("$.count", is(1)));
    }

    @Test
    void getCustomerPortfolio_withTierFilter() throws Exception {
        when(customerAnalyticsService.getCustomerPortfolios("GOLD")).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/dashboard/customer-portfolio").param("tier", "GOLD"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data", hasSize(0)))
                .andExpect(jsonPath("$.count", is(0)));

        verify(customerAnalyticsService).getCustomerPortfolios("GOLD");
    }

    @Test
    void getTopCustomers_returnsAllData() throws Exception {
        TopCustomerAum tc = new TopCustomerAum();
        tc.setCustomerId(1);
        tc.setCustomerName("Jane Doe");
        tc.setTier("PLATINUM");

        when(customerAnalyticsService.getTopCustomers(null)).thenReturn(List.of(tc));

        mockMvc.perform(get("/api/dashboard/top-customers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data", hasSize(1)))
                .andExpect(jsonPath("$.data[0].tier", is("PLATINUM")));
    }

    @Test
    void getTopCustomers_withTierFilter() throws Exception {
        when(customerAnalyticsService.getTopCustomers("GOLD")).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/dashboard/top-customers").param("tier", "GOLD"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data", hasSize(0)));

        verify(customerAnalyticsService).getTopCustomers("GOLD");
    }

    @Test
    void invalidTier_returnsBadRequest() throws Exception {
        when(customerAnalyticsService.getTopCustomers("DIAMOND"))
                .thenThrow(new InvalidRequestException("Invalid tier; expected one of PLATINUM, GOLD, SILVER, BRONZE"));

        mockMvc.perform(get("/api/dashboard/top-customers").param("tier", "DIAMOND"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success", is(false)));
    }

    @Test
    @WithAnonymousUser
    void customerData_requiresAuthentication() throws Exception {
        mockMvc.perform(get("/api/dashboard/customer-portfolio"))
                .andExpect(status().isUnauthorized());

        verify(customerAnalyticsService, never()).getCustomerPortfolios(any());
    }
}
