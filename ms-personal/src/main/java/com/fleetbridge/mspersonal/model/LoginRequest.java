package com.fleetbridge.mspersonal.model;

// Este DTO sirve para mapear los datos que vienen en el cuerpo (body) de la solicitud de login.
public class LoginRequest {
    private String username;
    private String password;

    // Constructor vacío
    public LoginRequest() {}

    // Constructor con campos
    public LoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Getters y Setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
