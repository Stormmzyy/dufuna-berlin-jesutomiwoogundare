package com.dufuna.berlin.jesutomiwoogundare.tax.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * Consistent error response returned by the API for all client errors.
 *
 * @param timestamp when the error occurred
 * @param status    the HTTP status code
 * @param error     the HTTP status reason phrase
 * @param message   a human-readable description of the error
 * @param path      the request path that caused the error
 */
@Schema(description = "Error response returned for client errors")
public record ApiErrorResponse(
        @Schema(description = "When the error occurred", example = "2026-12-12T14:00:00")
        LocalDateTime timestamp,
        @Schema(description = "HTTP status code", example = "400")
        int status,
        @Schema(description = "HTTP status reason phrase", example = "Bad Request")
        String error,
        @Schema(description = "Human-readable description of the error", example = "Income is required")
        String message,
        @Schema(description = "Request path that caused the error", example = "/api/v1/tax/calculate")
        String path) {
}
