module org.practica.javafx {
    requires javafx.controls;
    requires javafx.fxml;

    exports org.practica.javafx;     // tu paquete original
    exports org.checkbox.javafx;      // el nuevo paquete con CheckboxApplication
}