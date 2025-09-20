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
        ChoiceBox<Color> coloresBox = new ChoiceBox<>();
        coloresBox.getItems().addAll(Color.RED, Color.BLUE, Color.YELLOW, Color.GREEN);
        coloresBox.setValue(Color.GREEN);
        Label titulo = new Label("Elegi un color");
        Label mostrarColor = new Label("Mira el cambio de color!");
        mostrarColor.setTextFill(coloresBox.getValue());
        coloresBox.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            mostrarColor.setTextFill(newVal);
        });

        layout.getChildren().addAll(titulo, coloresBox, mostrarColor);

        return layout;

    }
}
