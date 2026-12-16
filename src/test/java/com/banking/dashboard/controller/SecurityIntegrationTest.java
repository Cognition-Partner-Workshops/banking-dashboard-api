package com.banking.dashboard.controller;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Base64;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, properties = {
        "banking.security.analyst.username=analyst",
        "banking.security.analyst.password={bcrypt}$2b$04$xECGm2sAQfmL0sfey2DEl.87MLIuiUsoaU4AFwQz1yc7NZRE/Fxxu",
        "banking.security.admin.username=admin",
        "banking.security.admin.password={bcrypt}$2b$04$FpumHEtmWRs/XDT/UR1M9.5q8eOibgRq5OvsRnW2I7./BPzrSrg0i"
})
@ActiveProfiles("test")
class SecurityIntegrationTest {

    @LocalServerPort
    private int port;

    private final HttpClient client = HttpClient.newHttpClient();

    @Test
    void apiDocsRequireAuthentication() throws Exception {
        assertThat(get("/v3/api-docs", null).statusCode()).isEqualTo(401);
        assertThat(get("/v3/api-docs", basic("analyst", "analyst-test-password")).statusCode()).isEqualTo(200);
    }

    @Test
    void wrongPasswordIsRejected() throws Exception {
        assertThat(get("/v3/api-docs", basic("analyst", "wrong")).statusCode()).isEqualTo(401);
    }

    @Test
    void schemaRequiresAdmin() throws Exception {
        assertThat(get("/api/schema/tables", null).statusCode()).isEqualTo(401);
        assertThat(get("/api/schema/tables", basic("analyst", "analyst-test-password")).statusCode()).isEqualTo(403);
        assertThat(get("/api/schema/tables", basic("admin", "admin-test-password")).statusCode()).isEqualTo(200);
    }

    @Test
    void unknownPathsAreDenied() throws Exception {
        assertThat(get("/actuator/env", null).statusCode()).isEqualTo(401);
        assertThat(get("/actuator/env", basic("admin", "admin-test-password")).statusCode()).isEqualTo(403);
    }

    @Test
    void responsesCarrySecurityHeaders() throws Exception {
        var response = get("/v3/api-docs", basic("analyst", "analyst-test-password"));
        assertThat(response.headers().firstValue("X-Content-Type-Options")).hasValue("nosniff");
        assertThat(response.headers().firstValue("Cache-Control")).hasValueSatisfying(v -> assertThat(v).contains("no-store"));
    }

    private HttpResponse<String> get(String path, String authorization) throws Exception {
        var builder = HttpRequest.newBuilder(URI.create("http://localhost:" + port + path))
                .timeout(Duration.ofSeconds(10));
        if (authorization != null) {
            builder.header("Authorization", authorization);
        }
        return client.send(builder.build(), HttpResponse.BodyHandlers.ofString());
    }

    private static String basic(String username, String password) {
        return "Basic " + Base64.getEncoder()
                .encodeToString((username + ":" + password).getBytes(StandardCharsets.UTF_8));
    }
}
