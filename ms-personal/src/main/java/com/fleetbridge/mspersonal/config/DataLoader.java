package com.fleetbridge.mspersonal.config;

import com.fleetbridge.mspersonal.model.User;
import com.fleetbridge.mspersonal.model.Role;
import com.fleetbridge.mspersonal.repo.UserRepository;
import com.fleetbridge.mspersonal.repo.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Clase de configuración que inicializa datos esenciales en la base de datos
 * al arrancar la aplicación.
 */
@Configuration
public class DataLoader {

    // Contraseña por defecto para el usuario administrador
    private static final String DEFAULT_PASSWORD = "admin123";
    private static final String ADMIN_ROLE = "ADMINISTRADOR";
    private static final String DEFAULT_USERNAME = "admin";

    /**
     * Define un bean de tipo CommandLineRunner. Este bean se ejecuta automáticamente
     * por Spring Boot inmediatamente después de que el contexto de la aplicación
     * haya sido cargado.
     *
     * @param userRepository Repositorio para interactuar con la tabla de usuarios.
     * @param roleRepository Repositorio para interactuar con la tabla de roles.
     * @param passwordEncoder Bean para cifrar la contraseña del usuario.
     * @return Una instancia de CommandLineRunner.
     */
    @Bean
    public CommandLineRunner initDatabase(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {
            // 1. Crear el rol ADMINISTRADOR si no existe
            if (roleRepository.findByName(ADMIN_ROLE).isEmpty()) {
                Role adminRole = new Role();
                adminRole.setName(ADMIN_ROLE);
                roleRepository.save(adminRole);
                System.out.println(">>> ✅ [MS-PERSONAL] Rol ADMINISTRADOR creado.");
            }

            // 2. Crear el usuario 'admin' si no existe
            if (userRepository.findByUsername(DEFAULT_USERNAME).isEmpty()) {
                // Obtener el rol que acabamos de asegurar que existe
                Role adminRole = roleRepository.findByName(ADMIN_ROLE)
                        .orElseThrow(() -> new RuntimeException("Error: Rol de administrador no encontrado."));

                User adminUser = new User();
                adminUser.setUsername(DEFAULT_USERNAME);
                adminUser.setFullName("Admin General");
                // Cifra la contraseña antes de guardarla (CRÍTICO para la seguridad)
                adminUser.setPassword(passwordEncoder.encode(DEFAULT_PASSWORD));
                adminUser.setRole(adminRole);

                userRepository.save(adminUser);
                System.out.println(">>> ✅ [MS-PERSONAL] Usuario Administrador Inicial creado: " + DEFAULT_USERNAME);
            } else {
                System.out.println(">>> ℹ️ [MS-PERSONAL] Usuario Administrador Inicial ya existe. Omitting creation.");
            }
        };
    }
}
