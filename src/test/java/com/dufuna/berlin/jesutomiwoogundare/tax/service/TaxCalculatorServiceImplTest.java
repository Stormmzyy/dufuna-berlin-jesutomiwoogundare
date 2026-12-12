package com.dufuna.berlin.jesutomiwoogundare.tax.service;

import com.dufuna.berlin.jesutomiwoogundare.tax.dto.TaxBracketResponse;
import com.dufuna.berlin.jesutomiwoogundare.tax.entity.TaxBracket;
import com.dufuna.berlin.jesutomiwoogundare.tax.repository.TaxBracketRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("TaxCalculatorServiceImpl")
class TaxCalculatorServiceImplTest {

    @Mock
    private TaxBracketRepository repository;

    private TaxCalculatorServiceImpl service() {
        return new TaxCalculatorServiceImpl(repository);
    }

    private void givenAustralianResidentBrackets() {
        when(repository.findAllByOrderByLowerBoundAsc()).thenReturn(List.of(
                new TaxBracket(new BigDecimal("0"), new BigDecimal("18200"), new BigDecimal("0")),
                new TaxBracket(new BigDecimal("18200"), new BigDecimal("37000"), new BigDecimal("0.19")),
                new TaxBracket(new BigDecimal("37000"), new BigDecimal("90000"), new BigDecimal("0.325")),
                new TaxBracket(new BigDecimal("90000"), new BigDecimal("180000"), new BigDecimal("0.37")),
                new TaxBracket(new BigDecimal("180000"), null, new BigDecimal("0.45"))));
    }

    private BigDecimal totalTaxFor(String income) {
        givenAustralianResidentBrackets();
        return service().calculateTax(new BigDecimal(income)).totalTax();
    }

    @Test
    @DisplayName("Income of 0 pays 0.00 tax")
    void calculateTax_zeroIncome_returnsZero() {
        assertThat(totalTaxFor("0")).isEqualTo(new BigDecimal("0.00"));
    }

    @Test
    @DisplayName("Income of 18,200 (tax-free threshold) pays 0.00 tax")
    void calculateTax_atTaxFreeThreshold_returnsZero() {
        assertThat(totalTaxFor("18200")).isEqualTo(new BigDecimal("0.00"));
    }

    @Test
    @DisplayName("Income of 18,201 pays 0.19 tax on the first dollar above the threshold")
    void calculateTax_oneDollarAboveThreshold_returnsNineteenCents() {
        assertThat(totalTaxFor("18201")).isEqualTo(new BigDecimal("0.19"));
    }

    @Test
    @DisplayName("Income of 37,000 pays 3,572.00 tax")
    void calculateTax_topOfSecondBracket_returns3572() {
        assertThat(totalTaxFor("37000")).isEqualTo(new BigDecimal("3572.00"));
    }

    @Test
    @DisplayName("Income of 90,000 pays 20,797.00 tax")
    void calculateTax_topOfThirdBracket_returns20797() {
        assertThat(totalTaxFor("90000")).isEqualTo(new BigDecimal("20797.00"));
    }

    @Test
    @DisplayName("Income of 180,000 pays 54,097.00 tax")
    void calculateTax_topOfFourthBracket_returns54097() {
        assertThat(totalTaxFor("180000")).isEqualTo(new BigDecimal("54097.00"));
    }

    @Test
    @DisplayName("Income of 200,000 pays 63,097.00 tax")
    void calculateTax_inTopBracket_returns63097() {
        assertThat(totalTaxFor("200000")).isEqualTo(new BigDecimal("63097.00"));
    }

    @Test
    @DisplayName("Breakdown lists the tax charged in each of the 5 brackets")
    void calculateTax_returnsPerBracketBreakdown() {
        givenAustralianResidentBrackets();

        TaxCalculationResult result = service().calculateTax(new BigDecimal("200000"));

        assertThat(result.income()).isEqualTo(new BigDecimal("200000.00"));
        assertThat(result.breakdown()).extracting(BracketTax::tax).containsExactly(
                new BigDecimal("0.00"),
                new BigDecimal("3572.00"),
                new BigDecimal("17225.00"),
                new BigDecimal("33300.00"),
                new BigDecimal("9000.00"));
        assertThat(result.breakdown()).extracting(BracketTax::taxableAmount).containsExactly(
                new BigDecimal("18200.00"),
                new BigDecimal("18800.00"),
                new BigDecimal("53000.00"),
                new BigDecimal("90000.00"),
                new BigDecimal("20000.00"));
    }

    @Test
    @DisplayName("Negative income throws IllegalArgumentException")
    void calculateTax_negativeIncome_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> service().calculateTax(new BigDecimal("-1")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("negative");
        verify(repository, never()).findAllByOrderByLowerBoundAsc();
    }

    @Test
    @DisplayName("Null income throws IllegalArgumentException")
    void calculateTax_nullIncome_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> service().calculateTax(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("null");
    }

    @Test
    @DisplayName("Missing brackets throw IllegalStateException")
    void calculateTax_noBrackets_throwsIllegalStateException() {
        when(repository.findAllByOrderByLowerBoundAsc()).thenReturn(List.of());

        assertThatThrownBy(() -> service().calculateTax(new BigDecimal("50000")))
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    @DisplayName("Constructor rejects a null repository")
    void constructor_nullRepository_throwsNullPointerException() {
        assertThatThrownBy(() -> new TaxCalculatorServiceImpl(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("getBrackets returns all brackets as DTOs ordered by lower bound")
    void getBrackets_returnsBracketDtosOrderedByLowerBound() {
        givenAustralianResidentBrackets();

        List<TaxBracketResponse> brackets = service().getBrackets();

        assertThat(brackets).hasSize(5);
        assertThat(brackets.get(0).lowerBound()).isEqualByComparingTo(BigDecimal.ZERO);
        assertThat(brackets.get(0).upperBound()).isEqualByComparingTo(new BigDecimal("18200"));
        assertThat(brackets.get(0).rate()).isEqualByComparingTo(BigDecimal.ZERO);
        assertThat(brackets.get(4).lowerBound()).isEqualByComparingTo(new BigDecimal("180000"));
        assertThat(brackets.get(4).upperBound()).isNull();
        assertThat(brackets.get(4).rate()).isEqualByComparingTo(new BigDecimal("0.45"));
    }
}
