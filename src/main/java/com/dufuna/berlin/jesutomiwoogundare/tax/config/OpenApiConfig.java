package com.dufuna.berlin.jesutomiwoogundare.tax.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configures the OpenAPI documentation served by springdoc at
 * {@code /swagger-ui.html}.
 */
@Configuration
public class OpenApiConfig {

    /**
     * Creates the OpenAPI metadata with a title and description.
     *
     * @return the OpenAPI configuration
     */
    @Bean
    public OpenAPI taxCalculatorOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Tax Calculator API")
                        .description("Australian resident income tax calculator. "
                                + "Calculates progressive tax from stored brackets "
                                + "and returns a per-bracket breakdown.")
                        .version("1.0"));
    }
}
