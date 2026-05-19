package org.example;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        TextField nombre = new TextField();
        TextField email  = new TextField();
        Label mensaje    = new Label();
        Button boton     = new Button("Enviar");

        boton.setOnAction(event -> {
            if (nombre.getText().isEmpty() || email.getText().isEmpty()) {
                mensaje.setText("Error: los campos son obligatorios.");
                mensaje.setTextFill(Color.RED);
            } else {
                mensaje.setText("Formulario enviado.");
                mensaje.setTextFill(Color.GREEN);
            }
        });

        VBox vbox = new VBox(10,
                new Label("Nombre:"), nombre,
                new Label("Email:"),  email,
                boton, mensaje
        );
        vbox.setStyle("-fx-padding: 15;");
        stage.setScene(new Scene(vbox, 300, 220));
        stage.setTitle("Validar");
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}