package com.uptc.login.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Login Service API")
                        .description("API for user authentication and management")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("UPTC")
                                .email("support@uptc.edu.co")));
    }
}