package com.uptc.employee.infrastructure.config;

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
                        .title("Employee Service API")
                        .description("API for employee management with DDD patterns")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("UPTC")
                                .email("support@uptc.edu.co")));
    }
}