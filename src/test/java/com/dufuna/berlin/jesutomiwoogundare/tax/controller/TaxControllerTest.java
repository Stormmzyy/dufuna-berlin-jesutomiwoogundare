package com.dufuna.berlin.jesutomiwoogundare.tax.controller;

import com.dufuna.berlin.jesutomiwoogundare.tax.dto.TaxBracketResponse;
import com.dufuna.berlin.jesutomiwoogundare.tax.service.BracketTax;
import com.dufuna.berlin.jesutomiwoogundare.tax.service.TaxCalculationResult;
import com.dufuna.berlin.jesutomiwoogundare.tax.service.TaxCalculatorService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TaxController.class)
class TaxControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TaxCalculatorService taxCalculatorService;

    private TaxCalculationResult sampleResult() {
        return new TaxCalculationResult(
                new BigDecimal("50000.00"),
                new BigDecimal("7797.00"),
                List.of(
                        new BracketTax(BigDecimal.ZERO, new BigDecimal("18200.00"),
                                new BigDecimal("0.0000"), new BigDecimal("18200.00"), new BigDecimal("0.00")),
                        new BracketTax(new BigDecimal("18200.00"), new BigDecimal("37000.00"),
                                new BigDecimal("0.1900"), new BigDecimal("18800.00"), new BigDecimal("3572.00")),
                        new BracketTax(new BigDecimal("37000.00"), new BigDecimal("90000.00"),
                                new BigDecimal("0.3250"), new BigDecimal("13000.00"), new BigDecimal("4225.00"))
                )
        );
    }

    @Test
    @DisplayName("POST /api/v1/tax/calculate returns 200 with tax result")
    void postCalculate_returnsOk() throws Exception {
        when(taxCalculatorService.calculateTax(any(BigDecimal.class))).thenReturn(sampleResult());

        mockMvc.perform(post("/api/v1/tax/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"income\": 50000}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.income").value(50000.00))
                .andExpect(jsonPath("$.totalTax").value(7797.00))
                .andExpect(jsonPath("$.breakdown").isArray())
                .andExpect(jsonPath("$.breakdown[1].tax").value(3572.00));
    }

    @Test
    @DisplayName("GET /api/v1/tax/calculate?income=50000 returns 200 with tax result")
    void getCalculate_returnsOk() throws Exception {
        when(taxCalculatorService.calculateTax(any(BigDecimal.class))).thenReturn(sampleResult());

        mockMvc.perform(get("/api/v1/tax/calculate").param("income", "50000"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.income").value(50000.00))
                .andExpect(jsonPath("$.totalTax").value(7797.00))
                .andExpect(jsonPath("$.breakdown").isArray());
    }

    @Test
    @DisplayName("GET /api/v1/tax/brackets returns 200 with bracket list")
    void getBrackets_returnsOk() throws Exception {
        when(taxCalculatorService.getBrackets()).thenReturn(List.of(
                new TaxBracketResponse(BigDecimal.ZERO, new BigDecimal("18200.00"), new BigDecimal("0.0000")),
                new TaxBracketResponse(new BigDecimal("18200.00"), new BigDecimal("37000.00"), new BigDecimal("0.1900"))
        ));

        mockMvc.perform(get("/api/v1/tax/brackets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].lowerBound").value(0))
                .andExpect(jsonPath("$[0].rate").value(0.0000))
                .andExpect(jsonPath("$[1].lowerBound").value(18200.00));
    }

    @Test
    @DisplayName("POST /api/v1/tax/calculate with negative income returns 400")
    void postCalculate_negativeIncome_returnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/v1/tax/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"income\": -1}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("Income must be zero or more"));
    }

    @Test
    @DisplayName("POST /api/v1/tax/calculate with missing income returns 400")
    void postCalculate_missingIncome_returnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/v1/tax/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("Income is required"));
    }

    @Test
    @DisplayName("POST /api/v1/tax/calculate with malformed JSON returns 400")
    void postCalculate_malformedJson_returnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/v1/tax/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{bad json}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("Malformed JSON request body"));
    }

    @Test
    @DisplayName("POST /api/v1/tax/calculate with non-numeric income returns 400")
    void postCalculate_nonNumericIncome_returnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/v1/tax/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"income\": \"abc\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    @DisplayName("GET /api/v1/tax/calculate with negative income returns 400")
    void getCalculate_negativeIncome_returnsBadRequest() throws Exception {
        when(taxCalculatorService.calculateTax(any(BigDecimal.class)))
                .thenThrow(new IllegalArgumentException("Income must not be negative"));

        mockMvc.perform(get("/api/v1/tax/calculate").param("income", "-1"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("Income must not be negative"));
    }

    @Test
    @DisplayName("GET /api/v1/tax/calculate with non-numeric income returns 400")
    void getCalculate_nonNumericIncome_returnsBadRequest() throws Exception {
        mockMvc.perform(get("/api/v1/tax/calculate").param("income", "abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("Income must be a valid number"));
    }

    @Test
    @DisplayName("GET /api/v1/tax/calculate with missing income returns 400")
    void getCalculate_missingIncome_returnsBadRequest() throws Exception {
        mockMvc.perform(get("/api/v1/tax/calculate"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("Income is required"));
    }
}
