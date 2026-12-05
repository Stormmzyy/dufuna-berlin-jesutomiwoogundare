package com.dufuna.berlin.jesutomiwoogundare.tax;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the tax calculator Spring Boot application.
 *
 * <p>Starts an embedded web server that exposes the tax calculation
 * endpoint and persists the tax brackets in an H2 file database.</p>
 */
@SpringBootApplication
public class TaxCalculatorApplication {

    /**
     * Starts the tax calculator application.
     *
     * @param args command line arguments passed to Spring Boot
     */
    public static void main(String[] args) {
        SpringApplication.run(TaxCalculatorApplication.class, args);
    }
}
