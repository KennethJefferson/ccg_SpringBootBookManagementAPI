package com.amigoscode;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application class.
 *
 * This is the entry point for the Book Management API.
 * The @SpringBootApplication annotation enables:
 * - Auto-configuration
 * - Component scanning (finds @Controller, @Service, @Repository)
 * - Configuration properties
 */
@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
