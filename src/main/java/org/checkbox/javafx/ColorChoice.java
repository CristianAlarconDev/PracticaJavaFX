package org.checkbox.javafx;

import javafx.scene.paint.Color;

public class ColorChoice {
    private String colorString;
    private Color color;

    ColorChoice(String colorString, Color color){
        this.colorString = colorString;
        this.color = color;
    }

    public Color getColor() {
        return this.color;
    }
    public String getColorNombre() {
        return this.colorString;
    }
    @Override
    public String toString(){
        return this.colorString;
    }
}
