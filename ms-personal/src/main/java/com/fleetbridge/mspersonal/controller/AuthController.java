package com.fleetbridge.mspersonal.controller;

import com.fleetbridge.mspersonal.model.User;
import com.fleetbridge.mspersonal.repo.UserRepository;
import com.fleetbridge.mspersonal.model.LoginRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // <<-- AÑADIDO

    // Inyectamos PasswordEncoder
    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder; // <<-- AÑADIDO
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody LoginRequest loginRequest) {
        Map<String, String> response = new HashMap<>();

        String username = loginRequest.getUsername() != null ? loginRequest.getUsername().trim() : "";
        String password = loginRequest.getPassword() != null ? loginRequest.getPassword() : "";

        // --- DEBUG: Inicio ---
        System.out.println("\n--- INICIO DE LOGIN ---");
        System.out.println(">>> [AUTH] Intento de Login para usuario: '" + username + "'");

        if (username.isEmpty()) {
            response.put("error", "Error de Autenticación: Usuario o contraseña incorrectos.");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        // 1. Buscamos el usuario
        Optional<User> userOptional = userRepository.findByUsername(username);

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            String dbHashedPassword = user.getPassword() != null ? user.getPassword() : ""; // Usamos getPassword()

            // 2. VERIFICACIÓN SEGURA DE CONTRASEÑA (TEXTO PLANO vs HASH)
            boolean passwordMatches = passwordEncoder.matches(password, dbHashedPassword); // <<-- CORREGIDO

            // --- DEBUG: Resultado de comparación ---
            System.out.println(">>> [AUTH] Contraseña en Request: [SECRETA]");
            System.out.println(">>> [AUTH] Hash en DB: '" + dbHashedPassword.substring(0, 10) + "...'");
            System.out.println(">>> [AUTH] Coincidencia de Contraseña (BCrypt): " + passwordMatches);

            if (passwordMatches) {
                // Autenticación Exitosa
                // NOTA: Asumiendo que getRole() y getName() existen en tu entidad User
                String roleName = (user.getRole() != null && user.getRole().getName() != null)
                        ? user.getRole().getName()
                        : "ROL NO DEFINIDO";

                response.put("message", "Login successful");
                response.put("username", user.getUsername());
                response.put("role", roleName);
                System.out.println(">>> [AUTH] Éxito: Login exitoso para el rol: " + roleName);
                return ResponseEntity.ok(response);
            }
        }

        // Respuesta en caso de fallo
        System.out.println(">>> [AUTH] Falla: Credenciales incorrectas.");
        response.put("error", "Error de Autenticación: Usuario o contraseña incorrectos.");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }
}
