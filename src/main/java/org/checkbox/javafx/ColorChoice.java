package org.checkbox.javafx;

import java.awt.*;

public class ColorChoice {
    private String colorString;
    private Color color;

    ColorChoice(String colorString, Color color){
        this.colorString = colorString;
        this.color = color;
    }

    public Color getColor() {
        return color;
    }
    public String getColorNombre() {
        return colorString;
    }
    @Override
    public String toString(){
        return colorString;
    }
}
