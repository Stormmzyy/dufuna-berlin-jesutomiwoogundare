package com.dufuna.berlin.jesutomiwoogundare.tax.config;

import com.dufuna.berlin.jesutomiwoogundare.tax.controller.TaxController;
import com.dufuna.berlin.jesutomiwoogundare.tax.service.TaxCalculatorService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpHeaders;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TaxController.class)
@DisplayName("CorsConfig")
class CorsConfigTest {

    private static final String BRACKETS_PATH = "/api/v1/tax/brackets";

    @MockitoBean
    private TaxCalculatorService taxCalculatorService;

    private static void assertAllowed(MockMvc mockMvc, String origin) throws Exception {
        mockMvc.perform(get(BRACKETS_PATH).header(HttpHeaders.ORIGIN, origin))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, origin));
    }

    private static void assertRejected(MockMvc mockMvc, String origin) throws Exception {
        mockMvc.perform(get(BRACKETS_PATH).header(HttpHeaders.ORIGIN, origin))
                .andExpect(status().isForbidden())
                .andExpect(header().doesNotExist(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN));
    }

    @Test
    @DisplayName("The default origin http://localhost:3000 is allowed")
    void defaultOrigin_isAllowed(@Autowired MockMvc mockMvc) throws Exception {
        assertAllowed(mockMvc, "http://localhost:3000");
    }

    @Test
    @DisplayName("An origin that is not configured is rejected with 403")
    void unknownOrigin_isRejected(@Autowired MockMvc mockMvc) throws Exception {
        assertRejected(mockMvc, "https://other.example.com");
    }

    @Nested
    @TestPropertySource(properties =
            "app.cors.allowed-origins=https://app.example.com, https://admin.example.com")
    @DisplayName("with a comma-separated list")
    class CommaSeparatedList {

        @Test
        @DisplayName("Every listed origin is allowed and the default no longer applies")
        void listedOrigins_areAllowed(@Autowired MockMvc mockMvc) throws Exception {
            assertAllowed(mockMvc, "https://app.example.com");
            assertAllowed(mockMvc, "https://admin.example.com");
            assertRejected(mockMvc, "http://localhost:3000");
        }
    }
}
