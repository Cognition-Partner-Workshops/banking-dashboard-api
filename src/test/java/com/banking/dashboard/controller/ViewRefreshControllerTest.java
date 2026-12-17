package com.banking.dashboard.controller;

import com.banking.dashboard.exception.RefreshInProgressException;
import com.banking.dashboard.service.ViewRefreshService;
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

import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ViewRefreshController.class)
@ActiveProfiles("test")
@Import({SecurityConfig.class, ApiUserConfig.class})
@WithMockUser(roles = "ADMIN")
class ViewRefreshControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ViewRefreshService viewRefreshService;

    @Test
    void refreshViews_success() throws Exception {
        doNothing().when(viewRefreshService).refreshAllViews();

        mockMvc.perform(post("/api/dashboard/refresh-views"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.message", is("All materialized views refreshed successfully")));
    }

    @Test
    void refreshViews_failure() throws Exception {
        doThrow(new RuntimeException("Database error")).when(viewRefreshService).refreshAllViews();

        mockMvc.perform(post("/api/dashboard/refresh-views"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.success", is(false)))
                .andExpect(jsonPath("$.message", is("Failed to refresh views")));
    }

    @Test
    void refreshViews_alreadyRunning_returnsConflict() throws Exception {
        doThrow(new RefreshInProgressException()).when(viewRefreshService).refreshAllViews();

        mockMvc.perform(post("/api/dashboard/refresh-views"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.success", is(false)));
    }

    @Test
    @WithMockUser(roles = "ANALYST")
    void refreshViews_analystIsForbidden() throws Exception {
        mockMvc.perform(post("/api/dashboard/refresh-views"))
                .andExpect(status().isForbidden());

        verify(viewRefreshService, never()).refreshAllViews();
    }

    @Test
    @WithAnonymousUser
    void refreshViews_requiresAuthentication() throws Exception {
        mockMvc.perform(post("/api/dashboard/refresh-views"))
                .andExpect(status().isUnauthorized());

        verify(viewRefreshService, never()).refreshAllViews();
    }
}
