package com.dufuna.berlin.jesutomiwoogundare.tax.controller;

import com.dufuna.berlin.jesutomiwoogundare.tax.service.TaxCalculationResult;
import com.dufuna.berlin.jesutomiwoogundare.tax.service.TaxCalculatorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Objects;

/**
 * REST endpoint for calculating income tax.
 *
 * <p>{@code GET /api/tax?income=50000} returns the income, the total tax
 * and a per-bracket breakdown as JSON. A missing, non-numeric or negative
 * income results in {@code 400 Bad Request} with an {@code error} message.</p>
 */
@RestController
@RequestMapping("/api/tax")
public class TaxController {

    private final TaxCalculatorService taxCalculatorService;

    /**
     * Creates the controller.
     *
     * @param taxCalculatorService the service that performs the calculation
     */
    public TaxController(TaxCalculatorService taxCalculatorService) {
        this.taxCalculatorService = Objects.requireNonNull(
                taxCalculatorService, "taxCalculatorService must not be null");
    }

    /**
     * Calculates the tax for the given income.
     *
     * @param income the annual taxable income
     * @return the calculation result
     */
    @GetMapping
    public TaxCalculationResult calculateTax(@RequestParam BigDecimal income) {
        return taxCalculatorService.calculateTax(income);
    }

    /**
     * Returns 400 when the income is rejected by the service, for example when it is negative.
     *
     * @param ex the exception thrown by the service
     * @return a 400 response with the error message
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleInvalidIncome(IllegalArgumentException ex) {
        return badRequest(ex.getMessage());
    }

    /**
     * Returns 400 when the {@code income} parameter is missing.
     *
     * @param ex the exception raised by Spring MVC
     * @return a 400 response with the error message
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<Map<String, String>> handleMissingIncome(MissingServletRequestParameterException ex) {
        return badRequest("Income is required");
    }

    /**
     * Returns 400 when the {@code income} parameter is not a number.
     *
     * @param ex the exception raised by Spring MVC
     * @return a 400 response with the error message
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, String>> handleNonNumericIncome(MethodArgumentTypeMismatchException ex) {
        return badRequest("Income must be a valid number");
    }

    private ResponseEntity<Map<String, String>> badRequest(String message) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", message));
    }
}
