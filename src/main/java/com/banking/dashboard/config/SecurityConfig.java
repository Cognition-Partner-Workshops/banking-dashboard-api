package com.banking.dashboard.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

@Configuration
@EnableWebSecurity
@EnableConfigurationProperties(ApiSecurityProperties.class)
public class SecurityConfig {

    public static final String ROLE_ANALYST = "ANALYST";
    public static final String ROLE_ADMIN = "ADMIN";

    private static final Logger log = LoggerFactory.getLogger(SecurityConfig.class);
    private static final Pattern HASHED_PASSWORD =
            Pattern.compile("^\\{(bcrypt|argon2@SpringSecurity_v5_8|pbkdf2@SpringSecurity_v5_8|scrypt@SpringSecurity_v5_8)}.+");

    @Bean
    public SecurityFilterChain apiSecurityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.GET, "/health", "/actuator/health", "/actuator/health/**").permitAll()
                        .requestMatchers("/error").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/dashboard/refresh-views").hasRole(ROLE_ADMIN)
                        .requestMatchers(HttpMethod.GET, "/api/schema/**").hasRole(ROLE_ADMIN)
                        .requestMatchers(HttpMethod.GET, "/api/dashboard/**").hasAnyRole(ROLE_ANALYST, ROLE_ADMIN)
                        .requestMatchers(HttpMethod.GET, "/v3/api-docs", "/v3/api-docs/**",
                                "/swagger-ui.html", "/swagger-ui/**").hasAnyRole(ROLE_ANALYST, ROLE_ADMIN)
                        .anyRequest().denyAll())
                .httpBasic(Customizer.withDefaults())
                // Stateless API authenticated per request via the Authorization header; no cookies to forge.
                .csrf(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable)
                .logout(AbstractHttpConfigurer::disable)
                .requestCache(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        return http.build();
    }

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
