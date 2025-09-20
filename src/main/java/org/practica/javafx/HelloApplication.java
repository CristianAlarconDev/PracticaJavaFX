package org.practica.javafx;

import javafx.application.Application;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.Scene;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage){
        VBox root = new VBox(10);

        Label instruccionLabel = new Label("Ingrese su nombre:");

        TextField nombreIngresado = new TextField();

        Label saludoLabel = new Label();

        Button ingresarBtn = new Button("Ingresar");

        ingresarBtn.setOnAction(e -> {
            String nombre = nombreIngresado.getText();
            if (nombre == null || nombre.isBlank()) {
                nombre = "Desconocido";
            }
            saludoLabel.setText("Hola " + nombre + "!");
        });


        root.getChildren().addAll(instruccionLabel, nombreIngresado, ingresarBtn, saludoLabel);

        Scene scene = new Scene(root, 300, 250);
        stage.setTitle("Bienvenido!!!");
        stage.setScene(scene);
        stage.sizeToScene();
        stage.show();

    }

}
