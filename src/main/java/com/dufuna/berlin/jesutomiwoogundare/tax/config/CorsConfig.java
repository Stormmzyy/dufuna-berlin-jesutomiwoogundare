package com.dufuna.berlin.jesutomiwoogundare.tax.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * CORS configuration that allows GET and POST requests on all API
 * endpoints from the origins listed in {@code app.cors.allowed-origins},
 * so trusted web applications can call the tax service from a browser.
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    private final String[] allowedOrigins;

    /**
     * Creates the configuration.
     *
     * @param allowedOrigins the allowed origins, read from the comma-separated
     *                       {@code app.cors.allowed-origins} property
     */
    public CorsConfig(@Value("${app.cors.allowed-origins}") String[] allowedOrigins) {
        this.allowedOrigins = allowedOrigins.clone();
    }

    /**
     * Registers a CORS mapping for all paths under {@code /api/}.
     *
     * @param registry the CORS registry provided by Spring MVC
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins(allowedOrigins)
                .allowedMethods("GET", "POST");
    }
}
