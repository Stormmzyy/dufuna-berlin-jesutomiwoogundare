package com.dufuna.berlin.jesutomiwoogundare.tax.service;

import com.dufuna.berlin.jesutomiwoogundare.tax.dto.TaxBracketResponse;
import com.dufuna.berlin.jesutomiwoogundare.tax.entity.TaxBracket;
import com.dufuna.berlin.jesutomiwoogundare.tax.repository.TaxBracketRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Default {@link TaxCalculatorService} that loads the brackets from a
 * {@link TaxBracketRepository} and applies them progressively.
 *
 * <p>For each bracket, only the part of the income that falls inside the
 * bracket is taxed at that bracket's rate. The bracket amounts are added
 * at full precision and the total is rounded to 2 decimal places.</p>
 */
@Service
public class TaxCalculatorServiceImpl implements TaxCalculatorService {

    private static final int MONEY_SCALE = 2;
    private static final RoundingMode ROUNDING = RoundingMode.HALF_UP;

    private final TaxBracketRepository repository;

    /**
     * Creates the service.
     *
     * @param repository the repository that supplies the tax brackets
     * @throws NullPointerException if {@code repository} is {@code null}
     */
    public TaxCalculatorServiceImpl(TaxBracketRepository repository) {
        this.repository = Objects.requireNonNull(repository, "repository must not be null");
    }

    /**
     * {@inheritDoc}
     *
     * @throws IllegalStateException if no tax brackets are stored
     */
    @Override
    public TaxCalculationResult calculateTax(BigDecimal income) {
        if (income == null) {
            throw new IllegalArgumentException("Income must not be null");
        }
        if (income.signum() < 0) {
            throw new IllegalArgumentException("Income must not be negative");
        }

        List<TaxBracket> brackets = repository.findAllByOrderByLowerBoundAsc();
        if (brackets == null || brackets.isEmpty()) {
            throw new IllegalStateException("No tax brackets are configured");
        }

        BigDecimal totalTax = BigDecimal.ZERO;
        List<BracketTax> breakdown = new ArrayList<>();

        for (TaxBracket bracket : brackets) {
            BigDecimal upperLimit = bracket.getUpperBound() == null
                    ? income
                    : income.min(bracket.getUpperBound());
            BigDecimal taxableAmount = upperLimit.subtract(bracket.getLowerBound()).max(BigDecimal.ZERO);
            BigDecimal bracketTax = taxableAmount.multiply(bracket.getRate());

            totalTax = totalTax.add(bracketTax);
            breakdown.add(new BracketTax(
                    bracket.getLowerBound(),
                    bracket.getUpperBound(),
                    bracket.getRate(),
                    taxableAmount.setScale(MONEY_SCALE, ROUNDING),
                    bracketTax.setScale(MONEY_SCALE, ROUNDING)));
        }

        return new TaxCalculationResult(
                income.setScale(MONEY_SCALE, ROUNDING),
                totalTax.setScale(MONEY_SCALE, ROUNDING),
                breakdown);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<TaxBracketResponse> getBrackets() {
        return repository.findAllByOrderByLowerBoundAsc().stream()
                .map(b -> new TaxBracketResponse(b.getLowerBound(), b.getUpperBound(), b.getRate()))
                .toList();
    }
}
