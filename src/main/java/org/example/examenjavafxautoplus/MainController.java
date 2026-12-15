package org.example.examenjavafxautoplus;

import javafx.collections.FXCollections;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MainController {
    @FXML
    private TextField txtBuscarMatricula;
    @FXML
    private ComboBox<String> cbTipo;
    @FXML
    private TableView<Vehiculo> tablaVehiculos;
    @FXML
    private TableColumn<Vehiculo, String> colMatricula;
    @FXML
    private TableColumn<Vehiculo, String> colTipo;
    @FXML
    private TableColumn<Vehiculo, String> colFechaMatriculacion;
    @FXML
    private TableColumn<Vehiculo, String> colPropietario;
    @FXML
    private TableColumn<Vehiculo, String> colTelefono;
    @FXML
    private TableColumn<Vehiculo, String> colReparaciones;
    @FXML
    private Button btnBorrar;
    @FXML
    private Button btnFicha;
    @FXML
    private Button btnAnadir;

    @FXML
    private void initialize() {
        configurarColumnas();
        configurarFiltros();
        btnBorrar.disableProperty().bind(
                tablaVehiculos.getSelectionModel().selectedItemProperty().isNull());
        btnFicha.disableProperty().bind(
                tablaVehiculos.getSelectionModel().selectedItemProperty().isNull());
    }

    private void configurarColumnas() {
        colMatricula.setCellValueFactory(new PropertyValueFactory<>("matricula"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colFechaMatriculacion.setCellValueFactory(dato ->
                new javafx.beans.property.SimpleStringProperty(
                        dato.getValue().getFechaMatriculacion() == null
                                ? "Sin fecha"
                                : dato.getValue().getFechaMatriculacion().toString()));
        colPropietario.setCellValueFactory(new PropertyValueFactory<>("propietario"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colReparaciones.setCellValueFactory(dato ->
                new javafx.beans.property.SimpleStringProperty(
                        resumirReparaciones(dato.getValue().getReparaciones())));
    }

    private void configurarFiltros() {
        cbTipo.setItems(FXCollections.observableArrayList(
                "Todos", "Turismo", "Furgoneta", "Moto"));
        cbTipo.setValue("Todos");

        FilteredList<Vehiculo> vehiculosFiltrados =
                new FilteredList<>(Data.getVehiculos(), vehiculo -> true);
        txtBuscarMatricula.textProperty().addListener((observable, anterior, nuevo) ->
                aplicarFiltros(vehiculosFiltrados));
        cbTipo.valueProperty().addListener((observable, anterior, nuevo) ->
                aplicarFiltros(vehiculosFiltrados));

        SortedList<Vehiculo> vehiculosOrdenados = new SortedList<>(vehiculosFiltrados);
        vehiculosOrdenados.comparatorProperty().bind(tablaVehiculos.comparatorProperty());
        tablaVehiculos.setItems(vehiculosOrdenados);
    }

    private void aplicarFiltros(FilteredList<Vehiculo> vehiculosFiltrados) {
        String matricula = txtBuscarMatricula.getText().trim().toLowerCase();
        String tipo = cbTipo.getValue();
        vehiculosFiltrados.setPredicate(vehiculo ->
                vehiculo.getMatricula().toLowerCase().contains(matricula)
                        && (tipo == null || tipo.equals("Todos") || vehiculo.getTipo().equals(tipo)));
    }

    private String resumirReparaciones(List<Reparacion> reparaciones) {
        if (reparaciones.isEmpty()) {
            return "Sin reparaciones";
        }

        List<String> resumenes = new ArrayList<>();
        for (Reparacion reparacion : reparaciones) {
            resumenes.add(String.format("%s: %s (%s €)",
                    reparacion.getFecha(),
                    reparacion.getMotivo(),
                    reparacion.getImporte().toPlainString().replace(".", ",")));
        }
        return String.join(" | ", resumenes);
    }

    /** Abre la pantalla para dar de alta un vehículo. */
    @FXML
    private void onAltaClick() throws IOException {
        SceneNavigator.navigateTo("alta-view.fxml", "Alta de vehículo");
    }

    /** Abre la pantalla de ficha del vehículo seleccionado. */
    @FXML
    private void onFichaClick() throws IOException {
        SceneNavigator.navigateTo("ficha-view.fxml", "Ficha del vehículo");
    }

    /** Pide confirmación antes de quitar el vehículo seleccionado de la lista. */
    @FXML
    private void onBorrarClick() {
        Vehiculo vehiculo = tablaVehiculos.getSelectionModel().getSelectedItem();
        if (vehiculo == null) {
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar borrado");
        confirmacion.setHeaderText("¿Borrar el vehículo " + vehiculo.getMatricula() + "?");
        confirmacion.setContentText("Esta acción también quitará sus reparaciones de la lista.");
        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            Data.getVehiculos().remove(vehiculo);
        }
    }
}
