package com.fleetbridge.mspersonal.model;

import jakarta.persistence.*;

@Entity
// 1. Mapeo de la Tabla: Indica que la entidad 'User' corresponde a la tabla 'usuarios'
@Table(name = "usuarios")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 2. Mapeo de Columna (Corregido):
    // Mapea el campo 'username' (Java) a la columna 'nombre' (PostgreSQL).
    // Se añade 'length=100' para asegurar compatibilidad con el esquema de la base de datos.
    @Column(name = "nombre", unique = true, nullable = false, length = 100)
    private String username;

    // Columna adicional 'correo'. Se asume length=100 y nullable=false por buenas prácticas.
    @Column(name = "correo", unique = true, nullable = false, length = 100)
    private String correo;

    // 3. Mapeo de Columna: Mapea el campo 'password' (Java) a la columna 'contrasena' (PostgreSQL)
    // Se usa 'length=255' porque BCrypt genera hashes largos.
    @Column(name = "contrasena", nullable = false, length = 255)
    private String password;

    // Relación con la entidad Role
    @ManyToOne(fetch = FetchType.EAGER) // <--- CRÍTICO: Asegura que el rol se carga para evitar el 500 (LazyInitializationException)
    // El nombre de la columna foránea es 'rol_id'
    @JoinColumn(name = "rol_id", nullable = false)
    private Role role;

    // Constructor sin argumentos requerido por JPA
    public User() {}

    // Constructor para el registro
    public User(String username, String password, String correo, Role role) {
        this.username = username;
        this.password = password;
        this.correo = correo;
        this.role = role;
    }

    // --- Getters y Setters ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public Role getRole() { return role; }
    // CORRECCIÓN: Se elimina el 'return' de un método 'void'
    public void setRole(Role role) { this.role = role; }
}
