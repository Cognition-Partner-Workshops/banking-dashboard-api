package com.banking.dashboard.config;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SecurityConfigTest {

    private final SecurityConfig config = new SecurityConfig();

    @Test
    void rejectsPlaintextPasswords() {
        var properties = new ApiSecurityProperties(
                new ApiSecurityProperties.Account("analyst", "plaintext"), null);

        assertThatThrownBy(() -> config.userDetailsService(properties))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageNotContaining("plaintext");
    }

    @Test
    void rejectsNoopPasswords() {
        var properties = new ApiSecurityProperties(
                null, new ApiSecurityProperties.Account("admin", "{noop}secret"));

        assertThatThrownBy(() -> config.userDetailsService(properties))
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    void grantsAdminBothRoles() {
        var properties = new ApiSecurityProperties(null, new ApiSecurityProperties.Account("admin",
                config.passwordEncoder().encode("x")));

        var admin = config.userDetailsService(properties).loadUserByUsername("admin");

        assertThat(admin.getAuthorities()).extracting(Object::toString)
                .containsExactlyInAnyOrder("ROLE_ANALYST", "ROLE_ADMIN");
    }
}
