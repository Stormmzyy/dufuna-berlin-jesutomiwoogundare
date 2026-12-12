package com.dufuna.berlin.jesutomiwoogundare.tax.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

/**
 * A single income tax bracket.
 *
 * <p>Income between {@code lowerBound} and {@code upperBound} is taxed at
 * {@code rate}. The top bracket has no upper limit, so its
 * {@code upperBound} is {@code null}. The rate is stored as a decimal
 * fraction, for example {@code 0.325} for 32.5%.</p>
 */
@Entity
@Table(name = "tax_bracket")
public class TaxBracket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "lower_bound", nullable = false, precision = 15, scale = 2)
    private BigDecimal lowerBound;

    @Column(name = "upper_bound", precision = 15, scale = 2)
    private BigDecimal upperBound;

    @Column(name = "rate", nullable = false, precision = 5, scale = 4)
    private BigDecimal rate;

    /**
     * No-argument constructor required by JPA.
     */
    protected TaxBracket() {
    }

    /**
     * Creates a tax bracket.
     *
     * @param lowerBound the income at which this bracket starts
     * @param upperBound the income at which this bracket ends, or {@code null} for the top bracket
     * @param rate       the tax rate as a decimal fraction, for example {@code 0.19}
     */
    public TaxBracket(BigDecimal lowerBound, BigDecimal upperBound, BigDecimal rate) {
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
        this.rate = rate;
    }

    /**
     * Returns the database identifier.
     *
     * @return the identifier, or {@code null} if the bracket has not been saved
     */
    public Long getId() {
        return id;
    }

    /**
     * Returns the income at which this bracket starts.
     *
     * @return the lower bound
     */
    public BigDecimal getLowerBound() {
        return lowerBound;
    }

    /**
     * Sets the income at which this bracket starts.
     *
     * @param lowerBound the lower bound
     */
    public void setLowerBound(BigDecimal lowerBound) {
        this.lowerBound = lowerBound;
    }

    /**
     * Returns the income at which this bracket ends.
     *
     * @return the upper bound, or {@code null} for the top bracket
     */
    public BigDecimal getUpperBound() {
        return upperBound;
    }

    /**
     * Sets the income at which this bracket ends.
     *
     * @param upperBound the upper bound, or {@code null} for the top bracket
     */
    public void setUpperBound(BigDecimal upperBound) {
        this.upperBound = upperBound;
    }

    /**
     * Returns the tax rate as a decimal fraction.
     *
     * @return the rate, for example {@code 0.19} for 19%
     */
    public BigDecimal getRate() {
        return rate;
    }

    /**
     * Sets the tax rate as a decimal fraction.
     *
     * @param rate the rate, for example {@code 0.19} for 19%
     */
    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    @Override
    public String toString() {
        return "TaxBracket{" +
                "id=" + id +
                ", lowerBound=" + lowerBound +
                ", upperBound=" + upperBound +
                ", rate=" + rate +
                '}';
    }
}
