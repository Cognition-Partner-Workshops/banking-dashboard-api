package com.banking.dashboard.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import static com.banking.dashboard.config.SecurityConfig.ROLE_ADMIN;
import static com.banking.dashboard.config.SecurityConfig.ROLE_ANALYST;

@Configuration
@EnableConfigurationProperties(ApiSecurityProperties.class)
public class ApiUserConfig {

    private static final Logger log = LoggerFactory.getLogger(ApiUserConfig.class);
    private static final Pattern HASHED_PASSWORD =
            Pattern.compile("^\\{(bcrypt|argon2@SpringSecurity_v5_8|pbkdf2@SpringSecurity_v5_8|scrypt@SpringSecurity_v5_8)}.+");

    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(ApiSecurityProperties properties) {
        List<UserDetails> users = new ArrayList<>();
        addUser(users, "analyst", properties.analyst(), ROLE_ANALYST);
        addUser(users, "admin", properties.admin(), ROLE_ANALYST, ROLE_ADMIN);
        if (users.isEmpty()) {
            log.warn("No API credentials configured (banking.security.*); all API requests will be rejected");
        }
        return new InMemoryUserDetailsManager(users);
    }

    private static void addUser(List<UserDetails> users, String name, ApiSecurityProperties.Account account,
                                String... roles) {
        if (account == null || !account.isConfigured()) {
            return;
        }
        if (!HASHED_PASSWORD.matcher(account.password()).matches()) {
            throw new IllegalStateException("banking.security." + name
                    + ".password must be a hashed value such as {bcrypt}$2a$...");
        }
        users.add(User.withUsername(account.username()).password(account.password()).roles(roles).build());
    }
}
