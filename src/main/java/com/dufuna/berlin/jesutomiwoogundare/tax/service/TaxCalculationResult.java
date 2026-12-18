package com.dufuna.berlin.jesutomiwoogundare.tax.service;

import java.math.BigDecimal;
import java.util.List;

/**
 * The result of a tax calculation.
 *
 * @param income    the income that was taxed, rounded to 2 decimal places
 * @param totalTax  the total tax payable, rounded to 2 decimal places
 * @param breakdown the tax charged in each bracket, from the lowest bracket to the highest
 */
public record TaxCalculationResult(BigDecimal income, BigDecimal totalTax, List<BracketTax> breakdown) {

    /**
     * Creates a result and stores an unmodifiable copy of the breakdown.
     *
     * @param income    the income that was taxed
     * @param totalTax  the total tax payable
     * @param breakdown the tax charged in each bracket
     */
    public TaxCalculationResult {
        breakdown = List.copyOf(breakdown);
    }
}
