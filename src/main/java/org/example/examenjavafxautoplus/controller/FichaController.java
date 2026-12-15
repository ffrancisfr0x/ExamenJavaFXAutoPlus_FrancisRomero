package org.example.examenjavafxautoplus.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.examenjavafxautoplus.SceneNavigator;
import org.example.examenjavafxautoplus.model.Reparacion;
import org.example.examenjavafxautoplus.model.Vehiculo;

import java.io.IOException;

public class FichaController {
    @FXML
    private Label lblMatricula;
    @FXML
    private Label lblTipo;
    @FXML
    private Label lblFechaMatriculacion;
    @FXML
    private Label lblPropietario;
    @FXML
    private Label lblTelefono;
    @FXML
    private TableView<Reparacion> tablaReparaciones;
    @FXML
    private TableColumn<Reparacion, String> colFecha;
    @FXML
    private TableColumn<Reparacion, String> colMotivo;
    @FXML
    private TableColumn<Reparacion, String> colImporte;

    /** Muestra los datos del vehículo seleccionado y su historial. */
    public void mostrarVehiculo(Vehiculo vehiculo) {
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo de la ficha no puede ser nulo.");
        }
        lblMatricula.setText(vehiculo.getMatricula());
        lblTipo.setText(vehiculo.getTipo());
        lblFechaMatriculacion.setText(vehiculo.getFechaMatriculacion() == null
                ? "No indicada" : vehiculo.getFechaMatriculacion().toString());
        lblPropietario.setText(vehiculo.getPropietario());
        lblTelefono.setText(vehiculo.getTelefono().isBlank()
                ? "No indicado" : vehiculo.getTelefono());

        colFecha.setCellValueFactory(dato ->
                new SimpleStringProperty(dato.getValue().getFecha().toString()));
        colMotivo.setCellValueFactory(new PropertyValueFactory<>("motivo"));
        colImporte.setCellValueFactory(dato ->
                new SimpleStringProperty(dato.getValue().getImporte().toPlainString()
                        .replace(".", ",") + " €"));
        tablaReparaciones.setItems(javafx.collections.FXCollections.observableArrayList(
                vehiculo.getReparaciones()));
    }

    /** Vuelve a la pantalla principal. */
    @FXML
    private void onVolverClick() throws IOException {
        SceneNavigator.navigateTo("main-view.fxml", "Gestión de vehículos");
    }
}
