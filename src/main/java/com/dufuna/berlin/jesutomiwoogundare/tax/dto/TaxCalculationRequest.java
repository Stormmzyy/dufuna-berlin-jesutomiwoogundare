package com.dufuna.berlin.jesutomiwoogundare.tax.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * Request body for the tax calculation endpoint.
 *
 * @param income the annual taxable income; must not be null and must be zero or more
 */
@Schema(description = "Request body for calculating income tax")
public record TaxCalculationRequest(
        @NotNull(message = "Income is required")
        @DecimalMin(value = "0", message = "Income must be zero or more")
        @Schema(description = "Annual taxable income", example = "50000")
        BigDecimal income) {
}
