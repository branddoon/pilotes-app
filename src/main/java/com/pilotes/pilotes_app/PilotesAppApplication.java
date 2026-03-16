package com.pilotes.pilotes_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point of the Pilotes application.
 *
 * <p>This Spring Boot application exposes a REST API for managing pilotes orders,
 * including user lookup and order creation with automatic status expiration.</p>
 *
 * @author Pilotes Team
 * @version 0.0.1-SNAPSHOT
 */
@SpringBootApplication
public class PilotesAppApplication {

    /**
     * Starts the Spring Boot application.
     *
     * @param args command-line arguments passed to the application
     */
    public static void main(String[] args) {
        SpringApplication.run(PilotesAppApplication.class, args);
    }
}
