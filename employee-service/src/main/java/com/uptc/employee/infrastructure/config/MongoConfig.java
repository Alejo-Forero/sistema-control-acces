package com.uptc.employee.infrastructure.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(basePackages = "com.uptc.employee.infrastructure.adapter.out.persistence.mongodb")
public class MongoConfig {
    // MongoDB configurations
}