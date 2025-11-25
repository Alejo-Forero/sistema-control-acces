package com.uptc.report.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Report Service API")
                        .description("API for generating access control reports with CQRS pattern")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("UPTC")
                                .email("support@uptc.edu.co")));
    }
}