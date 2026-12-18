package com.dufuna.berlin.jesutomiwoogundare.tax.controller;

import com.dufuna.berlin.jesutomiwoogundare.tax.service.BracketTax;
import com.dufuna.berlin.jesutomiwoogundare.tax.service.TaxCalculationResult;
import com.dufuna.berlin.jesutomiwoogundare.tax.service.TaxCalculatorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TaxController.class)
class TaxControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TaxCalculatorService taxCalculatorService;

    @Test
    void calculateTax_returnsOkWithJsonFields() throws Exception {
        TaxCalculationResult result = new TaxCalculationResult(
                new BigDecimal("50000.00"),
                new BigDecimal("7500.00"),
                List.of(new BracketTax(
                        BigDecimal.ZERO,
                        new BigDecimal("50000.00"),
                        new BigDecimal("0.1500"),
                        new BigDecimal("50000.00"),
                        new BigDecimal("7500.00")
                ))
        );
        when(taxCalculatorService.calculateTax(any(BigDecimal.class))).thenReturn(result);

        mockMvc.perform(get("/api/tax").param("income", "50000"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.income").value(50000.00))
                .andExpect(jsonPath("$.totalTax").value(7500.00))
                .andExpect(jsonPath("$.breakdown").isArray())
                .andExpect(jsonPath("$.breakdown[0].lowerBound").value(0))
                .andExpect(jsonPath("$.breakdown[0].tax").value(7500.00));
    }

    @Test
    void calculateTax_negativeIncome_returnsBadRequest() throws Exception {
        when(taxCalculatorService.calculateTax(any(BigDecimal.class)))
                .thenThrow(new IllegalArgumentException("Income must not be negative"));

        mockMvc.perform(get("/api/tax").param("income", "-1"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Income must not be negative"));
    }

    @Test
    void calculateTax_nonNumericIncome_returnsBadRequest() throws Exception {
        mockMvc.perform(get("/api/tax").param("income", "abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Income must be a valid number"));
    }

    @Test
    void calculateTax_missingIncome_returnsBadRequest() throws Exception {
        mockMvc.perform(get("/api/tax"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Income is required"));
    }
}
