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
        VBox layout = crearLayout();

        Scene scene = new Scene(layout, 300, 250);
        stage.setTitle("Bienvenido!!!");
        stage.setScene(scene);
        stage.sizeToScene();
        stage.show();

    }

    public VBox crearLayout(){
        VBox layout = new VBox(10);

        Label tituloLabel = crearLabel("Ingrese su nombre:");
        TextField nombreIngresado = pedirNombre();
        Label saludoLabel = crearLabel();
        Button ingresarBtn = new Button("Ingresar");

        ingresarBtn.setOnAction(e ->{
                saludarUsuario(nombreIngresado, saludoLabel);
        });

        layout.getChildren().addAll(tituloLabel, nombreIngresado, ingresarBtn, saludoLabel);
        return layout;
    }
    private Label crearLabel(String texto){
        Label label = new Label(texto);
        return label;
    }

    private Label crearLabel(){
        return crearLabel("");
    }
    private TextField pedirNombre(){
        TextField nombre = new TextField();
        nombre.setPromptText("Escriba aqui su nombre...");
        return nombre;
    }
    private void saludarUsuario(TextField nombreCampo, Label saludoLabel){
        SaludoServicio saludoServicio = new SaludoServicio();
        String saludo = saludoServicio.generarSaludo(nombreCampo.getText());
        saludoLabel.setText(saludo);

    }

}
