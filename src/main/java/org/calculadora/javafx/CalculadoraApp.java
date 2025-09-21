package org.calculadora.javafx;

import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.ObjectBinding;
import javafx.scene.control.Label;
import javafx.scene.control.ChoiceBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.paint.Color;

import javafx.scene.Scene;


public class CalculadoraApp extends Application{
    @Override
    public void start(Stage stage){
        VBox layout = crearLayout();
        Scene scene = new Scene(layout, 300, 300);
        stage.setTitle("Calculadora de Test");
        stage.setScene(scene);

        stage.show();
    }

    private VBox crearLayout(){
        VBox layout = new VBox(10);
        return layout;
    }
}
