package org.example.examenjavafxautoplus;

import javafx.beans.binding.Bindings;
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
import java.util.Locale;
import java.util.function.Predicate;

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
    private TableColumn<Vehiculo, String> colPropietario;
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
        colPropietario.setCellValueFactory(new PropertyValueFactory<>("propietario"));
    }

    private void configurarFiltros() {
        cbTipo.setItems(FXCollections.observableArrayList(
                "Todos", "Turismo", "Furgoneta", "Moto"));
        cbTipo.setValue("Todos");

        FilteredList<Vehiculo> vehiculosFiltrados = new FilteredList<>(Data.getVehiculos());
        vehiculosFiltrados.predicateProperty().bind(Bindings.createObjectBinding(() -> {
            String matricula = txtBuscarMatricula.getText().trim().toUpperCase(Locale.ROOT);
            String tipo = cbTipo.getValue();
            return (Predicate<Vehiculo>) vehiculo ->
                    vehiculo.getMatricula().toUpperCase(Locale.ROOT).contains(matricula)
                            && (tipo == null || tipo.equals("Todos") || vehiculo.getTipo().equals(tipo));
        }, txtBuscarMatricula.textProperty(), cbTipo.valueProperty()));

        SortedList<Vehiculo> vehiculosOrdenados = new SortedList<>(vehiculosFiltrados);
        vehiculosOrdenados.comparatorProperty().bind(tablaVehiculos.comparatorProperty());
        tablaVehiculos.setItems(vehiculosOrdenados);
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
        confirmacion.initOwner(btnBorrar.getScene().getWindow());
        confirmacion.setHeaderText("¿Borrar el vehículo " + vehiculo.getMatricula() + "?");
        confirmacion.setContentText("Se quitará de la lista junto con sus reparaciones.");
        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            Data.getVehiculos().remove(vehiculo);
        }
    }
}
