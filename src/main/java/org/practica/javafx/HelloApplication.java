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

        TextField nombreingresado = new TextField();
        nombreingresado.setPromptText("Escriba aqui su nombre...");

        Label saludoLabel = new Label();

        Button ingresarBtn = new Button("Ingresar");

        ingresarBtn.setOnAction(e -> {
            String nombre = nombreingresado.getText();
            if (nombre == null || nombre.isBlank()) {
                nombre = "Desconocido";
            }
            saludoLabel.setText("Hola " + nombre + "!");
        });


        root.getChildren().addAll(instruccionLabel, nombreingresado, ingresarBtn, saludoLabel);

        Scene scene = new Scene(root, 300, 250);
        stage.setTitle("Bienvenido!!!");
        stage.setScene(scene);
        stage.sizeToScene();
        stage.show();

    }

    public VBox crearLayout(){
        VBox layout = new VBox(10);
        Label tituloLabel = new Label("Ingrese su nombre:");

        TextField nombreIngresado = new TextField();
        nombreIngresado.setPromptText("Escriba aqui su nombre...");

        Label saludoLabel = new Label();

        Button ingresarBtn = new Button("Ingresar");
        ingresarBtn.setOnAction(e -> {
            SaludoServicio saludoServicio = new SaludoServicio();
            String nombre = saludoServicio.generarSaludo(nombreIngresado.getText());
        });
        layout.getChildren().addAll(tituloLabel, nombreIngresado, ingresarBtn, saludoLabel);
        return layout;
    }
}
