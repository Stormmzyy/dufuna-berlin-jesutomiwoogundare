package com.dufuna.berlin.jesutomiwoogundare.tax.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * A single tax bracket returned by the brackets endpoint.
 *
 * @param lowerBound the income at which this bracket starts
 * @param upperBound the income at which this bracket ends, or null for the top bracket
 * @param rate       the tax rate as a decimal fraction
 */
@Schema(description = "A single income tax bracket")
public record TaxBracketResponse(
        @Schema(description = "Income at which this bracket starts", example = "18200.00")
        BigDecimal lowerBound,
        @Schema(description = "Income at which this bracket ends, or null for the top bracket", example = "37000.00")
        BigDecimal upperBound,
        @Schema(description = "Tax rate as a decimal fraction", example = "0.1900")
        BigDecimal rate) {
}
