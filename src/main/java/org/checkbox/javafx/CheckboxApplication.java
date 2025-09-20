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
        ChoiceBox<Color> colores = new ChoiceBox<>();
        colores.getItems().addAll(Color.RED, Color.BLUE, Color.YELLOW, Color.GREEN);
        colores.setValue(Color.GREEN);
        Label label = new Label("Elegi tu color favorito:");
        layout.getChildren().addAll(label, colores);
        return layout;

    }
}
