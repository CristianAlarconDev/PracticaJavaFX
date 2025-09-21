package org.checkbox.javafx;

import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.scene.control.Label;
import javafx.scene.control.ChoiceBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.paint.Color;

import javafx.scene.Scene;

public class CheckboxApplication extends Application{
    private ChoiceBox<ColorChoice> coloresBox;
    private Label titulo;
    private Label mostrarColor;

    @Override
    public void start(Stage stage){
        this.coloresBox = new ChoiceBox<>();
        this.titulo = new Label("Elegi un color");
        this.mostrarColor = new Label("Mira el cambio de color!");

        VBox layout = crearLayout();
        Scene scene = new Scene(layout, 300, 250);
        stage.setTitle("Checkbox de Test");
        stage.setScene(scene);
        stage.sizeToScene();
        stage.show();

    }
    private void inicializarColores(){
        this.coloresBox.getItems().addAll(
                new ColorChoice("Rojo", Color.RED),
                new ColorChoice("Naranja", Color.ORANGE),
                new ColorChoice("Azul", Color.BLUE),
                new ColorChoice("Verde", Color.GREEN));
        ColorChoice defecto = coloresBox.getItems().get(3);
        coloresBox.setValue(defecto);
        mostrarColor.setTextFill(defecto.getColor());
    }
    private void iniciarBindings(){
        coloresBox.valueProperty().addListener(
                (_,
                 _, nuevoColor) -> {
                    cambioColor(nuevoColor, mostrarColor);
                });
    }
    private VBox crearLayout(){
        inicializarColores();
        iniciarBindings();
        VBox layout = new VBox(10, titulo, coloresBox, mostrarColor);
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
