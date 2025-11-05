package com.fleetbridge.mspersonal.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Clase de configuración para definir beans de seguridad.
 * Esta clase es responsable de proveer el bean PasswordEncoder
 * que requiere el AuthController.
 */
@Configuration
public class SecurityConfig {

    /**
     * Define el bean PasswordEncoder. Usamos BCrypt para la encriptación
     * segura de contraseñas, lo que resuelve el error de autowiring.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
