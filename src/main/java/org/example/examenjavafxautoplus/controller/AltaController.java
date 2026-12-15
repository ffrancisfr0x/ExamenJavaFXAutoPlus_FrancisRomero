package org.example.examenjavafxautoplus.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.example.examenjavafxautoplus.SceneNavigator;
import org.example.examenjavafxautoplus.data.Data;
import org.example.examenjavafxautoplus.model.Vehiculo;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

/** Controla la validación y el alta de vehículos desde su formulario. */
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
        // Los tipos se comparten con el modelo para evitar opciones distintas.
        cbTipo.getItems().setAll(Vehiculo.TIPOS);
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
        try {
            Vehiculo vehiculo = new Vehiculo(matricula, cbTipo.getValue(),
                    dpFechaMatriculacion.getValue(), propietario, telefono, List.of());
            Data.agregarVehiculo(vehiculo);
        } catch (IllegalArgumentException e) {
            lblError.setText(e.getMessage());
            return;
        }
        mostrarConfirmacion();
        SceneNavigator.navigateTo("main-view.fxml", "Gestión de vehículos");
    }

    /** Reúne los errores de todos los campos antes de permitir el alta. */
    private boolean validarFormulario() {
        limpiarErrores();
        StringBuilder errores = new StringBuilder();
        // Se revisan todos los campos para mostrar todos los problemas de una vez.
        validarMatricula(errores);
        validarTipo(errores);
        validarPropietario(errores);
        validarFecha(errores);
        validarTelefono(errores);

        lblError.setText(errores.toString().trim());
        return errores.isEmpty();
    }

    /** Comprueba formato, obligatoriedad y duplicados de la matrícula. */
    private void validarMatricula(StringBuilder errores) {
        String matricula = txtMatricula.getText().trim().toUpperCase(Locale.ROOT);
        if (matricula.isBlank()) {
            agregarError(errores, txtMatricula, "La matrícula es obligatoria. ");
        } else if (!matricula.matches("[0-9]{4}[A-Z]{3}")) {
            agregarError(errores, txtMatricula,
                    "La matrícula debe tener 4 números seguidos de 3 letras (ejemplo: 2468GHI). ");
        } else if (Data.existeMatricula(matricula)) {
            agregarError(errores, txtMatricula, "Ya existe un vehículo con esa matrícula. ");
        }
    }

    /** Comprueba que se haya elegido uno de los tipos admitidos. */
    private void validarTipo(StringBuilder errores) {
        if (cbTipo.getValue() == null) {
            agregarError(errores, cbTipo, "Selecciona un tipo. ");
        } else if (!Vehiculo.TIPOS.contains(cbTipo.getValue())) {
            agregarError(errores, cbTipo, "El tipo seleccionado no es válido. ");
        }
    }

    /** Permite nombres con letras y signos habituales, pero limita su longitud. */
    private void validarPropietario(StringBuilder errores) {
        String propietario = txtPropietario.getText().trim();
        if (propietario.isBlank()) {
            agregarError(errores, txtPropietario, "El propietario es obligatorio. ");
        } else if (propietario.length() > 100
                || !propietario.matches("[\\p{L}\\p{M} .'-]{2,100}")
                || !propietario.matches(".*[\\p{L}].*")) {
            agregarError(errores, txtPropietario,
                    "Escribe un nombre válido de hasta 100 caracteres. ");
        }
    }

    /** La fecha es opcional, aunque no puede estar en el futuro. */
    private void validarFecha(StringBuilder errores) {
        LocalDate fecha = dpFechaMatriculacion.getValue();
        if (fecha != null && fecha.isAfter(LocalDate.now())) {
            agregarError(errores, dpFechaMatriculacion,
                    "La fecha de matriculación no puede ser futura. ");
        }
    }

    /** El teléfono es opcional y, si se indica, debe tener nueve dígitos. */
    private void validarTelefono(StringBuilder errores) {
        String telefono = txtTelefono.getText().trim();
        if (!telefono.isBlank() && !telefono.matches("[0-9]{9}")) {
            agregarError(errores, txtTelefono, "El teléfono debe tener exactamente 9 dígitos. ");
        }
    }

    /** Marca el campo y añade su mensaje al resumen de errores. */
    private void agregarError(StringBuilder errores, Control campo, String mensaje) {
        marcarError(campo);
        errores.append(mensaje);
    }

    /** Quita los avisos previos para validar de nuevo desde cero. */
    private void limpiarErrores() {
        lblError.setText("");
        txtMatricula.getStyleClass().remove("campo-error");
        cbTipo.getStyleClass().remove("campo-error");
        dpFechaMatriculacion.getStyleClass().remove("campo-error");
        txtPropietario.getStyleClass().remove("campo-error");
        txtTelefono.getStyleClass().remove("campo-error");
    }

    /** Evita añadir dos veces la clase CSS de error al mismo control. */
    private void marcarError(Control campo) {
        if (!campo.getStyleClass().contains("campo-error")) {
            campo.getStyleClass().add("campo-error");
        }
    }

    /** Confirma el alta antes de volver al listado. */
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
