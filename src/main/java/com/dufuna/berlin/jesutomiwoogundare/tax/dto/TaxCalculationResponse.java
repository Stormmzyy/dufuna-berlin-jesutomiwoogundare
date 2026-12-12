package com.dufuna.berlin.jesutomiwoogundare.tax.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.List;

/**
 * Response body for the tax calculation endpoint.
 *
 * @param income    the income that was taxed
 * @param totalTax  the total tax payable
 * @param breakdown the tax charged in each bracket, from lowest to highest
 */
@Schema(description = "Result of a tax calculation")
public record TaxCalculationResponse(
        @Schema(description = "Income that was taxed", example = "50000.00")
        BigDecimal income,
        @Schema(description = "Total tax payable", example = "7797.00")
        BigDecimal totalTax,
        @Schema(description = "Tax charged in each bracket, from lowest to highest")
        List<BracketTaxResponse> breakdown) {

    /**
     * Creates a response and stores an unmodifiable copy of the breakdown.
     *
     * @param income    the income that was taxed
     * @param totalTax  the total tax payable
     * @param breakdown the tax charged in each bracket
     */
    public TaxCalculationResponse {
        breakdown = List.copyOf(breakdown);
    }
}
