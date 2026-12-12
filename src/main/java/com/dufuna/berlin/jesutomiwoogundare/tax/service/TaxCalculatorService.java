package com.dufuna.berlin.jesutomiwoogundare.tax.service;

import com.dufuna.berlin.jesutomiwoogundare.tax.dto.TaxBracketResponse;

import java.math.BigDecimal;
import java.util.List;

/**
 * Calculates income tax from the stored tax brackets.
 */
public interface TaxCalculatorService {

    /**
     * Calculates the progressive income tax for the given annual income.
     *
     * @param income the annual taxable income; must not be {@code null} or negative
     * @return the total tax rounded to 2 decimal places, with a per-bracket breakdown
     * @throws IllegalArgumentException if {@code income} is {@code null} or negative
     */
    TaxCalculationResult calculateTax(BigDecimal income);

    /**
     * Returns all stored tax brackets ordered by lower bound.
     *
     * @return an unmodifiable list of bracket DTOs from lowest to highest
     */
    List<TaxBracketResponse> getBrackets();
}
