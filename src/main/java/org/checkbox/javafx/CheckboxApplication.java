package org.checkbox.javafx;

import javafx.application.Application;
import javafx.scene.control.Label;
import javafx.scene.control.ChoiceBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.paint.Color;

import javafx.scene.Scene;

public class CheckboxApplication extends Application{
    public void start(Stage stage){
        VBox layout = crearLayout();

        Scene scene = new Scene(layout, 300, 250);
        stage.setTitle("Checkbox de Test");
        stage.setScene(scene);
        stage.sizeToScene();
        stage.show();

    }

    public VBox crearLayout(){
        VBox layout = new VBox(10);
        ChoiceBox<ColorChoice> coloresBox = new ChoiceBox<>();

        coloresBox.getItems().addAll(
                new ColorChoice("Rojo", Color.RED),
                new ColorChoice("Naranja", Color.ORANGE),
                new ColorChoice("Azul", Color.BLUE),
                new ColorChoice("Verde", Color.GREEN));



        Label titulo = new Label("Elegi un color");
        Label mostrarColor = new Label("Mira el cambio de color!");
        ColorChoice defecto = coloresBox.getItems().get(3);

        coloresBox.setValue(defecto);
        mostrarColor.setTextFill(defecto.getColor());

        coloresBox.valueProperty().addListener(
                (colorChoiceObs,
                 colorSeleccionado, nuevoColor) -> {
            cambioColor(nuevoColor, mostrarColor);
        });

        layout.getChildren().addAll(titulo, coloresBox, mostrarColor);

        return layout;

    }
    private void cambioColor(ColorChoice seleccion, Label labelColor) {
        if (seleccion != null) {
            labelColor.setTextFill(seleccion.getColor());
        } else {
            labelColor.setTextFill(Color.BLACK);
        }
    }
}
