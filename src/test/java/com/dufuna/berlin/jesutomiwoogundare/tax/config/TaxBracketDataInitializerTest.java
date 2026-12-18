package com.dufuna.berlin.jesutomiwoogundare.tax.config;

import com.dufuna.berlin.jesutomiwoogundare.tax.entity.TaxBracket;
import com.dufuna.berlin.jesutomiwoogundare.tax.repository.TaxBracketRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@DisplayName("TaxBracketDataInitializer")
class TaxBracketDataInitializerTest {

    @Autowired
    private TaxBracketRepository repository;

    @Autowired
    private CommandLineRunner seedTaxBrackets;

    @Test
    @DisplayName("Seeds the 5 Australian resident brackets on startup")
    void startup_seedsFiveBrackets() {
        List<TaxBracket> brackets = repository.findAllByOrderByLowerBoundAsc();

        assertThat(brackets).hasSize(5);
        assertThat(brackets).extracting(TaxBracket::getLowerBound)
                .usingElementComparator(BigDecimal::compareTo)
                .containsExactly(
                        new BigDecimal("0"),
                        new BigDecimal("18200"),
                        new BigDecimal("37000"),
                        new BigDecimal("90000"),
                        new BigDecimal("180000"));
        assertThat(brackets).extracting(TaxBracket::getRate)
                .usingElementComparator(BigDecimal::compareTo)
                .containsExactly(
                        new BigDecimal("0"),
                        new BigDecimal("0.19"),
                        new BigDecimal("0.325"),
                        new BigDecimal("0.37"),
                        new BigDecimal("0.45"));
        assertThat(brackets.get(4).getUpperBound()).isNull();
    }

    @Test
    @DisplayName("Running the seeder again does not duplicate the brackets")
    void seeder_runAgain_doesNotDuplicateBrackets() throws Exception {
        seedTaxBrackets.run();

        assertThat(repository.count()).isEqualTo(5);
    }
}
