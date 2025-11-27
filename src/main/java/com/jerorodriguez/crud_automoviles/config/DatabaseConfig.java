package com.jerorodriguez.crud_automoviles.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Configuración de la base de datos y JPA.
 * Habilita auditoría JPA y puede incluir inicializaciones al arrancar la aplicación.
 */
@Configuration
@EnableJpaAuditing
public class DatabaseConfig {

    private static final Logger logger = LoggerFactory.getLogger(DatabaseConfig.class);

    /**
     * Bean que se ejecuta al iniciar la aplicación.
     * Útil para realizar verificaciones o inicializaciones.
     */
    @Bean
    public CommandLineRunner initDatabase() {
        return args -> {
            logger.info("Configuración de base de datos inicializada correctamente");
        };
    }
}

