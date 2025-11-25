package com.uptc.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()

                .route("login-service", r -> r
                        .path("/login/**")
                        .uri("lb://login-service"))

                .route("employee-service", r -> r
                        .path("/employee/**")
                        .uri("lb://employee-service"))


                .route("report-service-by-date", r -> r
                        .path("/access/allemployeesbydate")
                        .uri("lb://report-service"))

                .route("report-service-by-employee", r -> r
                        .path("/access/employeebydates")
                        .uri("lb://report-service"))


                .route("access-service", r -> r
                        .path("/access/**")
                        .uri("lb://access-control-service"))

                .route("alert-service", r -> r
                        .path("/alert/**")
                        .uri("lb://alert-service"))

                .build();
    }
}