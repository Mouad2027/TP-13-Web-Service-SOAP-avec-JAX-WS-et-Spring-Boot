package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Application principale Spring Boot pour le service SOAP.
 * Cette classe constitue le point d'entrée de l'application et configure
 * automatiquement les composants Spring Boot nécessaires au fonctionnement
 * du service web SOAP.
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@SpringBootApplication
public class DemoApplication {

    /**
     * Point d'entrée de l'application.
     *
     * @param args Arguments de ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
