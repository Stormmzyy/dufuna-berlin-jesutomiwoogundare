package com.dufuna.berlin.jesutomiwoogundare.tax.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * The tax charged within a single bracket in a calculation response.
 *
 * @param lowerBound    the income at which the bracket starts
 * @param upperBound    the income at which the bracket ends, or null for the top bracket
 * @param rate          the bracket tax rate as a decimal fraction
 * @param taxableAmount the part of the income that falls inside the bracket
 * @param tax           the tax charged on the taxable amount
 */
@Schema(description = "Tax charged within a single bracket")
public record BracketTaxResponse(
        @Schema(description = "Income at which the bracket starts", example = "18200.00")
        BigDecimal lowerBound,
        @Schema(description = "Income at which the bracket ends, or null for the top bracket", example = "37000.00")
        BigDecimal upperBound,
        @Schema(description = "Tax rate as a decimal fraction", example = "0.1900")
        BigDecimal rate,
        @Schema(description = "Part of income that falls inside the bracket", example = "18800.00")
        BigDecimal taxableAmount,
        @Schema(description = "Tax charged on the taxable amount", example = "3572.00")
        BigDecimal tax) {
}
