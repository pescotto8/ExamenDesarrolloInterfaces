module tallermecanico {
    requires javafx.controls;
    requires javafx.fxml;

    // JavaFX necesita acceder por reflexión a estos paquetes
    opens tallermecanico.controlador to javafx.fxml;   // atributos @FXML
    opens tallermecanico.model to javafx.base;         // PropertyValueFactory
    exports tallermecanico.launcher;
}
