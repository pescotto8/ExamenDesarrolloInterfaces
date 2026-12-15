package tallermecanico.launcher;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        Parent root = readFXML("principal").load();
        preparar(stage, root, "Ventana principal");
        stage.show();
    }

    /** Devuelve el cargador de una vista, para poder pedirle después su controlador. */
    public static FXMLLoader readFXML(String vista) {
        return new FXMLLoader(App.class.getResource("/vista/" + vista + ".fxml"));
    }

    /** Abre una ventana modal sobre la ventana padre y espera a que se cierre. */
    public static void abrirModal(Parent root, String titulo, Window padre) {
        Stage stage = new Stage();
        stage.initModality(Modality.WINDOW_MODAL);
        stage.initOwner(padre);
        preparar(stage, root, titulo);
        stage.showAndWait();
    }

    private static void preparar(Stage stage, Parent root, String titulo) {
        stage.setScene(new Scene(root));
        stage.setTitle("Taller AutoPlus - " + titulo);
        stage.getIcons().add(new Image(App.class.getResource("/img/icono.png").toExternalForm()));
    }
}
