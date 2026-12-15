package tallermecanico.controlador;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.stage.Window;

/** Mensajes emergentes comunes a todas las ventanas, con el estilo de la aplicación. */
public class Alertas {

    private Alertas() {
    }

    public static void error(String mensaje, Window padre) {
        crear(Alert.AlertType.ERROR, "Error", mensaje, padre).showAndWait();
    }

    /** Devuelve true solo si el usuario pulsa «Sí». */
    public static boolean confirmar(String titulo, String mensaje, Window padre) {
        Alert alert = crear(Alert.AlertType.CONFIRMATION, titulo, mensaje, padre);
        ButtonType botonSi = new ButtonType("Sí", ButtonBar.ButtonData.YES);
        ButtonType botonNo = new ButtonType("No", ButtonBar.ButtonData.NO);
        alert.getButtonTypes().setAll(botonSi, botonNo);
        var resultado = alert.showAndWait();
        return resultado.isPresent() && resultado.get() == botonSi;
    }

    private static Alert crear(Alert.AlertType tipo, String titulo, String mensaje, Window padre) {
        Alert alert = new Alert(tipo);
        alert.initOwner(padre);
        alert.setHeaderText(null);
        alert.setTitle(titulo);
        alert.setContentText(mensaje);
        alert.getDialogPane().getStylesheets().add(
                Alertas.class.getResource("/css/estilo.css").toExternalForm());
        return alert;
    }
}
