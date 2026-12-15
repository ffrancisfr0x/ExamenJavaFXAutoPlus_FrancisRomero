package org.example.examenjavafxautoplus;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.util.List;

public class AltaController {
    @FXML
    private TextField txtMatricula;
    @FXML
    private ComboBox<String> cbTipo;
    @FXML
    private DatePicker dpFechaMatriculacion;
    @FXML
    private TextField txtPropietario;
    @FXML
    private TextField txtTelefono;
    @FXML
    private Label lblError;
    @FXML
    private Button btnGuardar;

    @FXML
    private void initialize() {
        cbTipo.getItems().setAll("Turismo", "Furgoneta", "Moto");
    }

    /** Valida el formulario y añade el vehículo a la lista local. */
    @FXML
    private void onGuardarClick() throws IOException {
        if (!validarFormulario()) {
            return;
        }
        String matricula = txtMatricula.getText().trim();
        String propietario = txtPropietario.getText().trim();
        String telefono = txtTelefono.getText().trim();
        Vehiculo vehiculo = new Vehiculo(matricula, cbTipo.getValue(),
                dpFechaMatriculacion.getValue(), propietario, telefono, List.of());
        Data.getVehiculos().add(vehiculo);
        mostrarConfirmacion();
        SceneNavigator.navigateTo("main-view.fxml", "Gestión de vehículos");
    }

    private boolean validarFormulario() {
        limpiarErrores();
        StringBuilder errores = new StringBuilder();
        if (txtMatricula.getText().isBlank()) {
            marcarError(txtMatricula);
            errores.append("La matrícula es obligatoria. ");
        }
        if (cbTipo.getValue() == null) {
            marcarError(cbTipo);
            errores.append("Selecciona un tipo. ");
        }
        if (txtPropietario.getText().isBlank()) {
            marcarError(txtPropietario);
            errores.append("El propietario es obligatorio. ");
        }
        String telefono = txtTelefono.getText().trim();
        if (!telefono.isBlank() && !telefono.matches("\\d+")) {
            marcarError(txtTelefono);
            errores.append("El teléfono solo admite números.");
        }

        lblError.setText(errores.toString().trim());
        return errores.isEmpty();
    }

    private void limpiarErrores() {
        lblError.setText("");
        txtMatricula.getStyleClass().remove("campo-error");
        cbTipo.getStyleClass().remove("campo-error");
        txtPropietario.getStyleClass().remove("campo-error");
        txtTelefono.getStyleClass().remove("campo-error");
    }

    private void marcarError(Control campo) {
        if (!campo.getStyleClass().contains("campo-error")) {
            campo.getStyleClass().add("campo-error");
        }
    }

    private void mostrarConfirmacion() {
        Alert aviso = new Alert(Alert.AlertType.INFORMATION);
        aviso.setTitle("Vehículo añadido");
        aviso.setHeaderText(null);
        aviso.setContentText("El vehículo se ha añadido correctamente.");
        aviso.initOwner(btnGuardar.getScene().getWindow());
        aviso.showAndWait();
    }

    /** Cancela el alta y vuelve al listado de vehículos. */
    @FXML
    private void onCancelarClick() throws IOException {
        SceneNavigator.navigateTo("main-view.fxml", "Gestión de vehículos");
    }
}
