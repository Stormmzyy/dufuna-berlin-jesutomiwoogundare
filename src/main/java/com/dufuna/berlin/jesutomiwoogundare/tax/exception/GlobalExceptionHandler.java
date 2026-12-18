package com.dufuna.berlin.jesutomiwoogundare.tax.exception;

import com.dufuna.berlin.jesutomiwoogundare.tax.dto.ApiErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.util.StringUtils;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;

/**
 * Global exception handler that returns consistent JSON error responses
 * for all client and server errors across the tax API.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * Handles validation errors from {@code @Valid} request bodies.
     *
     * @param ex      the validation exception
     * @param request the current HTTP request
     * @return a 400 response with the first validation error message
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleValidationErrors(
            MethodArgumentNotValidException ex, HttpServletRequest request) {
        String message = ex.getBindingResult().getFieldErrors().stream()
                .map(fe -> fe.getDefaultMessage())
                .findFirst()
                .orElse("Validation failed");
        return badRequest(message, request);
    }

    /**
     * Handles missing required query parameters.
     *
     * @param ex      the exception raised by Spring MVC
     * @param request the current HTTP request
     * @return a 400 response naming the missing parameter
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ApiErrorResponse> handleMissingParam(
            MissingServletRequestParameterException ex, HttpServletRequest request) {
        return badRequest(StringUtils.capitalize(ex.getParameterName()) + " is required", request);
    }

    /**
     * Handles type conversion errors, for example when income is not a number.
     *
     * @param ex      the exception raised by Spring MVC
     * @param request the current HTTP request
     * @return a 400 response naming the invalid parameter
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiErrorResponse> handleTypeMismatch(
            MethodArgumentTypeMismatchException ex, HttpServletRequest request) {
        Class<?> requiredType = ex.getRequiredType();
        boolean numeric = requiredType != null && Number.class.isAssignableFrom(requiredType);
        String problem = numeric ? " must be a valid number" : " has an invalid value";
        return badRequest(StringUtils.capitalize(ex.getName()) + problem, request);
    }

    /**
     * Handles malformed JSON request bodies.
     *
     * @param ex      the exception raised by the message converter
     * @param request the current HTTP request
     * @return a 400 response
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiErrorResponse> handleMalformedJson(
            HttpMessageNotReadableException ex, HttpServletRequest request) {
        return badRequest("Malformed JSON request body", request);
    }

    /**
     * Handles business rule violations such as negative income.
     *
     * @param ex      the exception thrown by the service
     * @param request the current HTTP request
     * @return a 400 response with the exception message
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiErrorResponse> handleIllegalArgument(
            IllegalArgumentException ex, HttpServletRequest request) {
        return badRequest(ex.getMessage(), request);
    }

    /**
     * Handles an invalid server state, for example when no tax brackets are stored.
     * The cause is logged and not exposed to the client.
     *
     * @param ex      the exception thrown by the service
     * @param request the current HTTP request
     * @return a 500 response with a generic message
     */
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ApiErrorResponse> handleIllegalState(
            IllegalStateException ex, HttpServletRequest request) {
        LOGGER.error("Invalid server state while handling {}", request.getRequestURI(), ex);
        return error(HttpStatus.INTERNAL_SERVER_ERROR,
                "The service is not ready to handle this request", HttpHeaders.EMPTY, request);
    }

    /**
     * Handles every exception without a more specific handler.
     *
     * <p>Spring MVC exceptions that define their own HTTP status, such as 404
     * or 405, keep that status and their headers. Anything else is logged and
     * returned as a 500 without exposing the cause.</p>
     *
     * @param ex      the unhandled exception
     * @param request the current HTTP request
     * @return a response with the matching status
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleUnexpected(Exception ex, HttpServletRequest request) {
        if (ex instanceof ErrorResponse springError) {
            HttpStatus status = HttpStatus.resolve(springError.getStatusCode().value());
            if (status != null && status.is4xxClientError()) {
                String detail = springError.getBody().getDetail();
                String message = detail != null ? detail : status.getReasonPhrase();
                return error(status, message, springError.getHeaders(), request);
            }
        }
        LOGGER.error("Unexpected error while handling {}", request.getRequestURI(), ex);
        return error(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred", HttpHeaders.EMPTY, request);
    }

    private ResponseEntity<ApiErrorResponse> badRequest(String message, HttpServletRequest request) {
        return error(HttpStatus.BAD_REQUEST, message, HttpHeaders.EMPTY, request);
    }

    private ResponseEntity<ApiErrorResponse> error(
            HttpStatus status, String message, HttpHeaders headers, HttpServletRequest request) {
        ApiErrorResponse body = new ApiErrorResponse(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                message,
                request.getRequestURI());
        return ResponseEntity.status(status).headers(headers).body(body);
    }
}
