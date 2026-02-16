package com.coiffeur;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Gestion Coiffeur application.
 * This is a Spring Boot REST API application for managing a hairdressing salon.
 * 
 * Endpoints:
 * - /api/clients - Customer management
 * - /api/coiffeurs - Hairdresser management
 * - /api/prestations - Services management
 * - /api/paiements - Payment management
 * - /api/rendezvous - Appointment management
 */
@SpringBootApplication
public class App {
    private static final Logger logger = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {
        logger.info("Starting Gestion Coiffeur Application...");
        SpringApplication.run(App.class, args);
        logger.info("Gestion Coiffeur Application started successfully!");
    }
}
