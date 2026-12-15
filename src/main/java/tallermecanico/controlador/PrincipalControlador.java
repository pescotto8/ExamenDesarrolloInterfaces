package tallermecanico.controlador;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import tallermecanico.launcher.App;
import tallermecanico.model.Vehiculo;
import tallermecanico.service.AppContext;
import tallermecanico.service.TallerService;

import java.io.IOException;

public class PrincipalControlador {

    private static final String TODOS = "Todos los tipos";

    @FXML private TextField txtBuscar;
    @FXML private ChoiceBox<String> choiceTipo;
    @FXML private TableView<Vehiculo> tabla;
    @FXML private TableColumn<Vehiculo, String> colTipo;
    @FXML private TableColumn<Vehiculo, String> colMatricula;
    @FXML private TableColumn<Vehiculo, String> colPropietario;
    @FXML private TableColumn<Vehiculo, String> colEliminar;
    @FXML private Label lblTurismos;
    @FXML private Label lblFurgonetas;
    @FXML private Label lblMotos;
    @FXML private Label lblTotal;

    private final TallerService service = AppContext.getService();
    private final ObservableList<Vehiculo> listado = FXCollections.observableArrayList();
    private final Image iconoPapelera =
            new Image(getClass().getResource("/img/papelera.png").toExternalForm());

    @FXML
    private void initialize() {
        // H1 Listado de vehículos
        tabla.setItems(listado);
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colMatricula.setCellValueFactory(new PropertyValueFactory<>("matricula"));
        colPropietario.setCellValueFactory(new PropertyValueFactory<>("propietario"));

        // H2 Búsqueda: cada cambio en los filtros actualiza el listado
        choiceTipo.getItems().add(TODOS);
        choiceTipo.getItems().addAll(TallerService.TIPOS);
        choiceTipo.setValue(TODOS);
        txtBuscar.textProperty().addListener((obs, old, nuevo) -> actualizarListado());
        choiceTipo.getSelectionModel().selectedItemProperty()
                .addListener((obs, old, nuevo) -> actualizarListado());

        // H3 Baja de vehículo: un botón papelera en cada fila
        colEliminar.setCellValueFactory(new PropertyValueFactory<>("matricula"));
        colEliminar.setCellFactory(column -> crearCeldaEliminar());

        // H6 Ficha de vehículo: doble clic en cualquier dato de la fila
        colTipo.setCellFactory(column -> crearCeldaTexto());
        colMatricula.setCellFactory(column -> crearCeldaTexto());
        colPropietario.setCellFactory(column -> crearCeldaTexto());

        actualizarListado();
        actualizarResumen();
    }

    private void actualizarListado() {
        String tipo = choiceTipo.getValue().equals(TODOS) ? null : choiceTipo.getValue();
        listado.setAll(service.buscar(txtBuscar.getText(), tipo));
        tabla.sort(); // mantiene el orden si se ha pulsado una cabecera
    }

    // H4 Resumen
    private void actualizarResumen() {
        lblTurismos.setText("Turismos: " + service.contarPorTipo(TallerService.TURISMO));
        lblFurgonetas.setText("Furgonetas: " + service.contarPorTipo(TallerService.FURGONETA));
        lblMotos.setText("Motos: " + service.contarPorTipo(TallerService.MOTO));
        lblTotal.setText("Total facturado: " + Formato.euros(service.getTotalFacturado()));
    }

    // H5 Alta de vehículo
    @FXML
    private void nuevoVehiculo() throws IOException {
        Parent root = App.readFXML("alta").load();
        App.abrirModal(root, "Dar de alta", tabla.getScene().getWindow());
        actualizarListado();
        actualizarResumen();
    }

    private void eliminar(Vehiculo vehiculo) {
        boolean confirmado = Alertas.confirmar("Eliminar",
                "¿Desea eliminar el vehículo " + vehiculo.getMatricula()
                        + " de " + vehiculo.getPropietario() + "?",
                tabla.getScene().getWindow());
        if (confirmado) {
            service.eliminar(vehiculo);
            actualizarListado();
            actualizarResumen();
        }
    }

    private void abrirFicha(Vehiculo vehiculo) {
        try {
            FXMLLoader loader = App.readFXML("ficha");
            Parent root = loader.load();
            FichaControlador ficha = loader.getController();
            ficha.setVehiculo(vehiculo);
            App.abrirModal(root, "Ficha", tabla.getScene().getWindow());
            actualizarResumen();
        } catch (IOException ex) {
            ex.printStackTrace();
            Alertas.error("No se ha podido abrir la ficha.", tabla.getScene().getWindow());
        }
    }

    private TableCell<Vehiculo, String> crearCeldaTexto() {
        TableCell<Vehiculo, String> celda = new TableCell<>() {
            @Override
            protected void updateItem(String texto, boolean empty) {
                super.updateItem(texto, empty);
                setText(empty ? null : texto);
            }
        };
        celda.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2 && !celda.isEmpty()) {
                abrirFicha(listado.get(celda.getIndex()));
            }
        });
        return celda;
    }

    private TableCell<Vehiculo, String> crearCeldaEliminar() {
        ImageView icono = new ImageView(iconoPapelera);
        icono.setFitHeight(20);
        icono.setPreserveRatio(true);
        Button boton = new Button();
        boton.setGraphic(icono);
        boton.getStyleClass().add("boton-papelera");

        TableCell<Vehiculo, String> celda = new TableCell<>() {
            @Override
            protected void updateItem(String matricula, boolean empty) {
                super.updateItem(matricula, empty);
                setGraphic(empty ? null : boton);
            }
        };
        boton.setOnAction(e -> {
            tabla.getSelectionModel().select(celda.getIndex());
            eliminar(listado.get(celda.getIndex()));
        });
        return celda;
    }
}
