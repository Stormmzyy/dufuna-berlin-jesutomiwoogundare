package com.dufuna.berlin.jesutomiwoogundare.tax.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * CORS configuration that allows GET and POST requests on all API
 * endpoints from any origin, so external applications can call the
 * tax service from a browser.
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    /**
     * Registers a CORS mapping for all paths under {@code /api/}.
     *
     * @param registry the CORS registry provided by Spring MVC
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("*")
                .allowedMethods("GET", "POST");
    }
}
