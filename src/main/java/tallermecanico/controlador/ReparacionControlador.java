package tallermecanico.controlador;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import tallermecanico.model.Vehiculo;
import tallermecanico.service.AppContext;
import tallermecanico.service.TallerService;

import java.time.LocalDate;

public class ReparacionControlador {

    @FXML private DatePicker dateFecha;
    @FXML private TextField txtMotivo;
    @FXML private TextField txtImporte;

    private final TallerService service = AppContext.getService();
    private Vehiculo vehiculo;

    @FXML
    private void initialize() {
        dateFecha.setValue(LocalDate.now());
    }

    /** Recibe de la ficha el vehículo al que se añade la reparación. */
    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    @FXML
    private void guardar() {
        try {
            service.registrarReparacion(vehiculo, Formato.leerFecha(dateFecha),
                    txtMotivo.getText(), txtImporte.getText());
            volver();
        } catch (IllegalArgumentException ex) {
            Alertas.error(ex.getMessage(), txtMotivo.getScene().getWindow());
        }
    }

    @FXML
    private void volver() {
        Stage stage = (Stage) txtMotivo.getScene().getWindow();
        stage.close();
    }
}
