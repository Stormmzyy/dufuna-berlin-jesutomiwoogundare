package com.dufuna.berlin.jesutomiwoogundare.tax.service;

import java.math.BigDecimal;

/**
 * A stored tax bracket as seen by the service layer, independent of the web contract.
 *
 * @param lowerBound the income at which the bracket starts
 * @param upperBound the income at which the bracket ends, or {@code null} for the top bracket
 * @param rate       the bracket's tax rate as a decimal fraction
 */
public record TaxBracketDetails(BigDecimal lowerBound, BigDecimal upperBound, BigDecimal rate) {
}
