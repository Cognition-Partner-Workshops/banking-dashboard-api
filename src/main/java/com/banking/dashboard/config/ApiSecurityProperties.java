package com.banking.dashboard.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("banking.security")
public record ApiSecurityProperties(Account analyst, Account admin) {

    public record Account(String username, String password) {

        boolean isConfigured() {
            return username != null && !username.isBlank() && password != null && !password.isBlank();
        }
    }
}
