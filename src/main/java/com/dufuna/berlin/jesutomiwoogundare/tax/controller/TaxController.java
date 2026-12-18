package com.dufuna.berlin.jesutomiwoogundare.tax.controller;

import com.dufuna.berlin.jesutomiwoogundare.tax.dto.ApiErrorResponse;
import com.dufuna.berlin.jesutomiwoogundare.tax.dto.BracketTaxResponse;
import com.dufuna.berlin.jesutomiwoogundare.tax.dto.TaxBracketResponse;
import com.dufuna.berlin.jesutomiwoogundare.tax.dto.TaxCalculationRequest;
import com.dufuna.berlin.jesutomiwoogundare.tax.dto.TaxCalculationResponse;
import com.dufuna.berlin.jesutomiwoogundare.tax.service.BracketTax;
import com.dufuna.berlin.jesutomiwoogundare.tax.service.TaxBracketDetails;
import com.dufuna.berlin.jesutomiwoogundare.tax.service.TaxCalculationResult;
import com.dufuna.berlin.jesutomiwoogundare.tax.service.TaxCalculatorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

/**
 * REST controller for the tax calculation API.
 *
 * <p>All endpoints live under {@code /api/v1/tax}. The controller delegates
 * to {@link TaxCalculatorService} and never accesses the repository directly.</p>
 */
@RestController
@RequestMapping("/api/v1/tax")
@Tag(name = "Tax Calculator", description = "Calculate Australian resident income tax")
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
     * Calculates tax for the income provided in a JSON request body.
     *
     * @param request the request containing the income
     * @return the calculation result with income, total tax and breakdown
     */
    @PostMapping("/calculate")
    @Operation(summary = "Calculate tax from a JSON body",
            description = "Accepts an income in a JSON body and returns the total tax with a per-bracket breakdown.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Tax calculated successfully",
                            content = @Content(schema = @Schema(implementation = TaxCalculationResponse.class))),
                    @ApiResponse(responseCode = "400", description = "Invalid, negative, missing or non-numeric income, or malformed JSON",
                            content = @Content(schema = @Schema(implementation = ApiErrorResponse.class),
                                    examples = @ExampleObject(value = """
                                            {"timestamp":"2026-12-12T14:00:00","status":400,"error":"Bad Request","message":"Income is required","path":"/api/v1/tax/calculate"}""")))
            })
    public TaxCalculationResponse calculateTaxPost(@Valid @RequestBody TaxCalculationRequest request) {
        return toResponse(taxCalculatorService.calculateTax(request.income()));
    }

    /**
     * Calculates tax for the income provided as a query parameter.
     *
     * @param income the annual taxable income
     * @return the calculation result with income, total tax and breakdown
     */
    @GetMapping("/calculate")
    @Operation(summary = "Calculate tax from a query parameter",
            description = "Accepts an income as a query parameter and returns the total tax with a per-bracket breakdown.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Tax calculated successfully",
                            content = @Content(schema = @Schema(implementation = TaxCalculationResponse.class))),
                    @ApiResponse(responseCode = "400", description = "Invalid, negative, missing or non-numeric income",
                            content = @Content(schema = @Schema(implementation = ApiErrorResponse.class),
                                    examples = @ExampleObject(value = """
                                            {"timestamp":"2026-12-12T14:00:00","status":400,"error":"Bad Request","message":"Income must be a valid number","path":"/api/v1/tax/calculate"}""")))
            })
    public TaxCalculationResponse calculateTaxGet(@RequestParam BigDecimal income) {
        return toResponse(taxCalculatorService.calculateTax(income));
    }

    /**
     * Returns all stored tax brackets ordered by lower bound.
     *
     * @return the list of brackets
     */
    @GetMapping("/brackets")
    @Operation(summary = "List all tax brackets",
            description = "Returns the stored tax brackets ordered by lower bound.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Brackets retrieved successfully")
            })
    public List<TaxBracketResponse> getBrackets() {
        return taxCalculatorService.getBrackets().stream()
                .map(this::toTaxBracketResponse)
                .toList();
    }

    private TaxBracketResponse toTaxBracketResponse(TaxBracketDetails bracket) {
        return new TaxBracketResponse(bracket.lowerBound(), bracket.upperBound(), bracket.rate());
    }

    private TaxCalculationResponse toResponse(TaxCalculationResult result) {
        List<BracketTaxResponse> breakdown = result.breakdown().stream()
                .map(this::toBracketResponse)
                .toList();
        return new TaxCalculationResponse(result.income(), result.totalTax(), breakdown);
    }

    private BracketTaxResponse toBracketResponse(BracketTax bt) {
        return new BracketTaxResponse(
                bt.lowerBound(), bt.upperBound(), bt.rate(), bt.taxableAmount(), bt.tax());
    }
}
