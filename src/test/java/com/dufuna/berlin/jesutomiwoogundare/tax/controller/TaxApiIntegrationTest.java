package com.dufuna.berlin.jesutomiwoogundare.tax.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;

/**
 * Integration test that starts the full application context and sends
 * real HTTP requests through every layer, from the controller down
 * to the H2 database.
 */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
@DisplayName("Tax API integration test")
class TaxApiIntegrationTest {

    @Autowired
    private RestTestClient restTestClient;

    @Test
    @DisplayName("POST /api/v1/tax/calculate with income 50000 returns totalTax 7797.00")
    void postCalculate_income50000_returnsTotalTax7797() {
        restTestClient
                .post().uri("/api/v1/tax/calculate")
                .contentType(MediaType.APPLICATION_JSON)
                .body("{\"income\": 50000}")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.income").isEqualTo(50000.00)
                .jsonPath("$.totalTax").isEqualTo(7797.00)
                .jsonPath("$.breakdown").isArray();
    }

    @Test
    @DisplayName("GET /api/v1/tax/calculate?income=50000 returns totalTax 7797.00")
    void getCalculate_income50000_returnsTotalTax7797() {
        restTestClient
                .get().uri("/api/v1/tax/calculate?income=50000")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.income").isEqualTo(50000.00)
                .jsonPath("$.totalTax").isEqualTo(7797.00)
                .jsonPath("$.breakdown.length()").isEqualTo(5);
    }

    @Test
    @DisplayName("GET /api/v1/tax/brackets returns the 5 seeded brackets in order")
    void getBrackets_returnsSeededBrackets() {
        restTestClient
                .get().uri("/api/v1/tax/brackets")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.length()").isEqualTo(5)
                .jsonPath("$[0].lowerBound").isEqualTo(0.00)
                .jsonPath("$[1].rate").isEqualTo(0.19)
                .jsonPath("$[4].lowerBound").isEqualTo(180000.00);
    }

    @Test
    @DisplayName("GET /actuator/health returns status UP")
    void getHealth_returnsUp() {
        restTestClient
                .get().uri("/actuator/health")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.status").isEqualTo("UP");
    }
}
