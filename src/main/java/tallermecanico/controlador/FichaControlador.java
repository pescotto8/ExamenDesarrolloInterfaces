package tallermecanico.controlador;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import tallermecanico.launcher.App;
import tallermecanico.model.Reparacion;
import tallermecanico.model.Vehiculo;

import java.io.IOException;

public class FichaControlador {

    private static final String SIN_DATOS = "Sin datos";

    @FXML private Label lblTitulo;
    @FXML private Label lblMatricula;
    @FXML private Label lblTipo;
    @FXML private Label lblPropietario;
    @FXML private Label lblTelefono;
    @FXML private Label lblFecha;
    @FXML private TableView<Reparacion> tabla;
    @FXML private TableColumn<Reparacion, String> colFecha;
    @FXML private TableColumn<Reparacion, String> colMotivo;
    @FXML private TableColumn<Reparacion, String> colImporte;
    @FXML private Label lblNumero;
    @FXML private Label lblCoste;

    private final ObservableList<Reparacion> listado = FXCollections.observableArrayList();
    private Vehiculo vehiculo;

    @FXML
    private void initialize() {
        tabla.setItems(listado);
        colFecha.setCellValueFactory(cellData ->
                new SimpleStringProperty(Formato.fecha(cellData.getValue().getFecha())));
        colMotivo.setCellValueFactory(new PropertyValueFactory<>("motivo"));
        colImporte.setCellValueFactory(cellData ->
                new SimpleStringProperty(Formato.euros(cellData.getValue().getImporte())));
    }

    /** Recibe de la ventana principal el vehículo que hay que mostrar. */
    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
        lblTitulo.setText("Ficha del vehículo " + vehiculo.getMatricula());
        lblMatricula.setText(vehiculo.getMatricula());
        lblTipo.setText(vehiculo.getTipo());
        lblPropietario.setText(vehiculo.getPropietario());
        lblTelefono.setText(vehiculo.getTelefono().isEmpty() ? SIN_DATOS : vehiculo.getTelefono());
        lblFecha.setText(vehiculo.getFechaMatriculacion() == null
                ? SIN_DATOS : Formato.fecha(vehiculo.getFechaMatriculacion()));
        actualizarHistorial();
    }

    private void actualizarHistorial() {
        listado.setAll(vehiculo.getReparaciones());
        // H8 Ver totales
        lblNumero.setText("Reparaciones: " + vehiculo.getReparaciones().size());
        lblCoste.setText("Coste total: " + Formato.euros(vehiculo.getCosteTotal()));
    }

    // H7 Registrar reparación
    @FXML
    private void nuevaReparacion() throws IOException {
        FXMLLoader loader = App.readFXML("reparacion");
        Parent root = loader.load();
        ReparacionControlador controlador = loader.getController();
        controlador.setVehiculo(vehiculo);
        App.abrirModal(root, "Nueva reparación", tabla.getScene().getWindow());
        actualizarHistorial();
    }

    @FXML
    private void volver() {
        Stage stage = (Stage) tabla.getScene().getWindow();
        stage.close();
    }
}
