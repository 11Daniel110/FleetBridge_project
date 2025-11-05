package com.fleetbridge.client;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.net.http.*;
import java.net.URI;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import java.net.ConnectException;

public class JavaFXApp extends Application {

    private final ObjectMapper mapper = new ObjectMapper();

    // URL de Login
    private static final String LOGIN_URL = "http://localhost:8081/api/auth/login";

    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("FleetBridge - Login");

        var lblUser = new Label("Usuario");
        var txtUser = new TextField();
        var lblPass = new Label("Contraseña");
        var txtPass = new PasswordField();
        var btn = new Button("Ingresar");
        var status = new Label("Estado: Listo"); // Mensaje inicial

        // Estilos y mensajes de ayuda
        txtUser.setPromptText("Nombre de Usuario");
        txtPass.setPromptText("Contraseña");
        btn.getStyleClass().add("button-primary");

        // Contenedor de la interfaz de login
        var loginBox = new VBox(15, lblUser, txtUser, lblPass, txtPass, btn, status);
        loginBox.getStyleClass().add("login-box"); // Clase CSS para el estilo del box

        // Usamos BorderPane para centrar el VBox
        var root = new BorderPane();
        root.setCenter(loginBox);

        // CSS en línea para estilos de la aplicación
        String css = """
            .root {
                -fx-background-color: #e9ecef; /* Color de fondo gris claro */
            }
            .label {
                -fx-font-weight: bold;
                -fx-text-fill: #495057; /* Texto gris oscuro */
            }
            .login-box {
                -fx-padding: 30;
                -fx-spacing: 15;
                -fx-background-color: white;
                -fx-border-radius: 8;
                -fx-background-radius: 8;
                -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0.5, 0, 0); /* Sombra sutil */
                -fx-max-width: 350px;
                -fx-alignment: center; /* Centra los elementos dentro del VBox */
            }
            .text-field, .password-field {
                -fx-padding: 10;
                -fx-border-color: #ced4da;
                -fx-border-radius: 4;
                -fx-background-color: #f8f9fa;
            }
            .button-primary {
                -fx-background-color: #007bff; /* Azul primario */
                -fx-text-fill: white;
                -fx-padding: 10 20;
                -fx-font-weight: bold;
                -fx-cursor: hand;
                -fx-background-radius: 6;
                -fx-font-size: 16px;
            }
            .button-primary:hover {
                -fx-background-color: #0056b3; /* Azul más oscuro al pasar el ratón */
            }
            .status {
                -fx-text-fill: #495057;
                -fx-font-style: italic;
            }
        """;

        btn.setOnAction(ev -> {
            status.setText("Estado: Conectando...");
            status.getStyleClass().setAll("status");
            try {
                var client = HttpClient.newHttpClient();

                // Usamos "username" y "password" que es lo que espera el LoginRequestDto
                var body = mapper.writeValueAsString(Map.of("username", txtUser.getText(), "password", txtPass.getText()));

                var req = HttpRequest.newBuilder(URI.create(LOGIN_URL))
                        .header("Content-Type","application/json")
                        .POST(HttpRequest.BodyPublishers.ofString(body))
                        .build();

                var resp = client.send(req, HttpResponse.BodyHandlers.ofString());

                if(resp.statusCode() == 200){
                    // Si el login es exitoso (código 200)
                    var m = mapper.readValue(resp.body(), Map.class);
                    // Asume que el servidor devuelve el nombre completo o el rol en el body
                    String responseRole = m.containsKey("role") ? (String) m.get("role") : "Desconocido";
                    status.setText("✅ Éxito de Autenticación. Bienvenido " + txtUser.getText() + ". Rol: " + responseRole);
                    status.getStyleClass().setAll("status-success"); // Clase CSS para éxito
                } else if (resp.statusCode() == 401) {
                    // Si el servidor devuelve 401: Unauthorized (No autorizado)
                    status.setText("❌ Error de Autenticación: Usuario o contraseña incorrectos.");
                    status.getStyleClass().setAll("status-error"); // Clase CSS para error
                } else if (resp.statusCode() == 404) {
                    // Si aún devuelve 404 a pesar de la URL correcta, significa que la ruta no existe en el controlador
                    status.setText("❌ Error 404: La ruta del servidor ("+ LOGIN_URL +") no fue encontrada. Verifique el AuthController.");
                    status.getStyleClass().setAll("status-error");
                } else {
                    // Cualquier otro error HTTP
                    status.setText("❌ Error HTTP " + resp.statusCode() + ": " + resp.body());
                    status.getStyleClass().setAll("status-error");
                }
            } catch(ConnectException e) {
                // Excepción específica de que el host/puerto no responde
                status.setText("❌ ERROR DE CONEXIÓN: Asegúrate de que los microservicios están ACTIVO en el puerto 8081.");
                status.getStyleClass().setAll("status-error");
            } catch(Exception e){
                // Cualquier otra excepción
                System.err.println("Error inesperado en el cliente: " + e.getMessage());
                status.setText("❌ Error inesperado: " + e.getClass().getSimpleName());
                status.getStyleClass().setAll("status-error");
            }
        });

        // Clase CSS para el status:
        String statusCss = """
            .status-success {
                -fx-text-fill: #28a745; /* Verde para éxito */
                -fx-font-weight: bold;
            }
            .status-error {
                -fx-text-fill: #dc3545; /* Rojo para error */
                -fx-font-weight: bold;
            }
        """;
        css += statusCss;

        var scene = new Scene(root, 500, 350); // Aumentamos un poco el tamaño
        scene.getStylesheets().add("data:text/css," + java.net.URLEncoder.encode(css, "UTF-8"));

        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args){ launch(); }
}
