package tallermecanico.controlador;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import tallermecanico.service.AppContext;
import tallermecanico.service.TallerService;

public class AltaControlador {

    @FXML private TextField txtMatricula;
    @FXML private ChoiceBox<String> choiceTipo;
    @FXML private DatePicker dateFecha;
    @FXML private TextField txtPropietario;
    @FXML private TextField txtTelefono;

    private final TallerService service = AppContext.getService();

    @FXML
    private void initialize() {
        choiceTipo.getItems().addAll(TallerService.TIPOS);

        // El teléfono solo admite números: si se escribe otra cosa, se deja como estaba
        txtTelefono.textProperty().addListener((obs, old, nuevo) -> {
            if (!nuevo.matches("[0-9]*")) {
                txtTelefono.setText(old);
            }
        });
    }

    @FXML
    private void guardar() {
        try {
            service.altaVehiculo(txtMatricula.getText(), choiceTipo.getValue(),
                    Formato.leerFecha(dateFecha), txtPropietario.getText(), txtTelefono.getText());
            volver();
        } catch (IllegalArgumentException ex) {
            Alertas.error(ex.getMessage(), txtMatricula.getScene().getWindow());
        }
    }

    @FXML
    private void volver() {
        Stage stage = (Stage) txtMatricula.getScene().getWindow();
        stage.close();
    }
}
