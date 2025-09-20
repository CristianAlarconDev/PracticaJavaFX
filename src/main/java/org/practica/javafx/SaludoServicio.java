package org.practica.javafx;

public class SaludoServicio {

    public String generarSaludo(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            nombre = "Desconocido";
        }
        return "Hola "+nombre+" !";
    }
}
