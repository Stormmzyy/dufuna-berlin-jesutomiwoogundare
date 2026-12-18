package com.dufuna.berlin.jesutomiwoogundare.tax.service;

import java.math.BigDecimal;

/**
 * The tax charged within a single bracket.
 *
 * @param lowerBound    the income at which the bracket starts
 * @param upperBound    the income at which the bracket ends, or {@code null} for the top bracket
 * @param rate          the bracket's tax rate as a decimal fraction
 * @param taxableAmount the part of the income that falls inside the bracket, rounded to 2 decimal places
 * @param tax           the tax charged on {@code taxableAmount}, rounded to 2 decimal places
 */
public record BracketTax(BigDecimal lowerBound,
                         BigDecimal upperBound,
                         BigDecimal rate,
                         BigDecimal taxableAmount,
                         BigDecimal tax) {
}
