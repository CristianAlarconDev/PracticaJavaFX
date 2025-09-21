package org.calculadora.javafx;

import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.ObjectBinding;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.paint.Color;

import javafx.scene.Scene;


public class CalculadoraApp extends Application{
    @Override
    public void start(Stage stage){
        VBox layout = crearLayout();
        Scene scene = new Scene(layout, 300, 400);
        stage.setTitle("Calculadora de Test");
        stage.setScene(scene);

        stage.show();
    }

    private VBox crearLayout(){
        VBox layout = new VBox(10);

        TextField primerNumeroCampo = pedirNumero();
        TextField segundoNumeroCampo = pedirNumero();

        Label resultado = new Label("Resultado:");

        Button sumarBtn = new Button("+");
        Button restarBtn = new Button("-");
        Button multiplicarBtn = new Button("*");
        Button dividirBtn = new Button("/");


        sumarBtn.setOnAction(e ->{
             Double resultadoCalculado = new Calculadora().sumar(
                    Double.parseDouble(primerNumeroCampo.getText()),
                    Double.parseDouble(segundoNumeroCampo.getText()));
            resultado.setText("Resultado: " + resultadoCalculado);
        });
        restarBtn.setOnAction(e ->{
            Double resultadoCalculado = new Calculadora().restar(
                    Double.parseDouble(primerNumeroCampo.getText()),
                    Double.parseDouble(segundoNumeroCampo.getText()));
            resultado.setText("Resultado: " + resultadoCalculado);
        });
        multiplicarBtn.setOnAction(e ->{
            Double resultadoCalculado = new Calculadora().multiplicar(
                    Double.parseDouble(primerNumeroCampo.getText()),
                    Double.parseDouble(segundoNumeroCampo.getText()));
            resultado.setText("Resultado: " + resultadoCalculado);
        });
        dividirBtn.setOnAction(e ->{
            Double resultadoCalculado = new Calculadora().dividir(
                    Double.parseDouble(primerNumeroCampo.getText()),
                    Double.parseDouble(segundoNumeroCampo.getText()));
            resultado.setText("Resultado: " + resultadoCalculado);
        });

        layout.getChildren().addAll(primerNumeroCampo,
                segundoNumeroCampo, resultado,
                sumarBtn, restarBtn, multiplicarBtn, dividirBtn);

        return layout;
    }
    private TextField pedirNumero(){
        TextField numero = new TextField();
        numero.setPromptText("Escriba aqui un numero");
        return numero;
    }
}
