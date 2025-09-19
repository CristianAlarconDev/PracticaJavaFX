module org.practica.javafx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens org.practica.javafx to javafx.fxml;
    exports org.practica.javafx;
}