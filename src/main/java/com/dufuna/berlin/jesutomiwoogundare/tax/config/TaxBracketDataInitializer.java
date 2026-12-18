package com.dufuna.berlin.jesutomiwoogundare.tax.config;

import com.dufuna.berlin.jesutomiwoogundare.tax.entity.TaxBracket;
import com.dufuna.berlin.jesutomiwoogundare.tax.repository.TaxBracketRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

/**
 * Seeds the Australian resident income tax brackets on startup.
 *
 * <p>The brackets are only inserted when the table is empty, so they are
 * stored once and then reused across requests and application restarts.</p>
 */
@Configuration
public class TaxBracketDataInitializer {

    private static final Logger LOGGER = LoggerFactory.getLogger(TaxBracketDataInitializer.class);

    /**
     * Creates a runner that inserts the default brackets if none are stored yet.
     *
     * @param repository the repository used to check for and save the brackets
     * @return the startup runner
     */
    @Bean
    public CommandLineRunner seedTaxBrackets(TaxBracketRepository repository) {
        return args -> {
            long existing = repository.count();
            if (existing == 0) {
                repository.saveAll(defaultBrackets());
                LOGGER.info("Seeded the default tax brackets");
            } else {
                LOGGER.info("Found {} tax brackets, skipping seeding", existing);
            }
        };
    }

    /**
     * Returns the Australian resident income tax brackets.
     *
     * @return a new list of unsaved brackets, from the lowest to the highest
     */
    public static List<TaxBracket> defaultBrackets() {
        return List.of(
                new TaxBracket(new BigDecimal("0"), new BigDecimal("18200"), new BigDecimal("0")),
                new TaxBracket(new BigDecimal("18200"), new BigDecimal("37000"), new BigDecimal("0.19")),
                new TaxBracket(new BigDecimal("37000"), new BigDecimal("90000"), new BigDecimal("0.325")),
                new TaxBracket(new BigDecimal("90000"), new BigDecimal("180000"), new BigDecimal("0.37")),
                new TaxBracket(new BigDecimal("180000"), null, new BigDecimal("0.45")));
    }
}
