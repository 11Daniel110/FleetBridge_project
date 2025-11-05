package com.fleetbridge.mspersonal.utils; // Podrías necesitar un package temporal

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

// CLASE UTILITARIA PARA GENERAR HASH BCrypt
public class PasswordHashingTool {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String rawPassword = "admin123";
        // Genera el hash de la contraseña en texto plano
        String encodedPassword = encoder.encode(rawPassword);

        System.out.println("Contraseña original: " + rawPassword);
        System.out.println("HASH BCrypt (Guarda este en la BD): " + encodedPassword);
    }
}

