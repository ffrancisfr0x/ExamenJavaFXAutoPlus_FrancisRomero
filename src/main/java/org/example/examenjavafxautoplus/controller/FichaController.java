package org.example.examenjavafxautoplus.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.binding.Bindings;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import org.example.examenjavafxautoplus.SceneNavigator;
import org.example.examenjavafxautoplus.model.Reparacion;
import org.example.examenjavafxautoplus.model.Vehiculo;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Locale;

/** Muestra los datos, el historial y los totales del vehículo seleccionado. */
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
    @FXML
    private Label lblNumeroReparaciones;
    @FXML
    private Label lblCosteTotal;
    private Vehiculo vehiculoActual;

    /** Muestra los datos del vehículo seleccionado y su historial. */
    public void mostrarVehiculo(Vehiculo vehiculo) {
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo de la ficha no puede ser nulo.");
        }
        vehiculoActual = vehiculo;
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
                new SimpleStringProperty(String.format(Locale.forLanguageTag("es-ES"),
                        "%.2f €", dato.getValue().getImporte())));
        // La misma lista alimenta la tabla y los bindings de los totales.
        tablaReparaciones.setItems(vehiculo.getReparaciones());
        lblNumeroReparaciones.textProperty().bind(Bindings.createStringBinding(
                () -> "Reparaciones: " + vehiculo.getReparaciones().size(),
                vehiculo.getReparaciones()));
        lblCosteTotal.textProperty().bind(Bindings.createStringBinding(
                () -> "Coste total: " + String.format(Locale.forLanguageTag("es-ES"),
                        "%.2f €", calcularCosteTotal()),
                vehiculo.getReparaciones()));
    }

    private BigDecimal calcularCosteTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (Reparacion reparacion : vehiculoActual.getReparaciones()) {
            // Se usa BigDecimal para sumar importes Double sin acumular su error binario.
            total = total.add(BigDecimal.valueOf(reparacion.getImporte()));
        }
        return total;
    }

    /** Abre el formulario para registrar una reparación del vehículo actual. */
    @FXML
    private void onAnadirReparacionClick() {
        if (vehiculoActual == null) {
            return;
        }

        Dialog<Reparacion> dialogo = crearDialogoReparacion();
        Reparacion reparacion = dialogo.showAndWait().orElse(null);
        if (reparacion != null) {
            vehiculoActual.agregarReparacion(reparacion);
        }
    }

    /** Prepara el formulario y evita cerrar el diálogo si hay errores. */
    private Dialog<Reparacion> crearDialogoReparacion() {
        Dialog<Reparacion> dialogo = new Dialog<>();
        dialogo.setTitle("Registrar reparación");
        dialogo.initOwner(tablaReparaciones.getScene().getWindow());
        dialogo.getDialogPane().setPrefWidth(600);
        ButtonType guardar = new ButtonType("Guardar", ButtonBar.ButtonData.OK_DONE);
        dialogo.getDialogPane().getButtonTypes().addAll(guardar, ButtonType.CANCEL);

        DatePicker dpFecha = new DatePicker();
        TextField txtMotivo = new TextField();
        TextField txtImporte = new TextField();
        Label lblError = new Label();
        lblError.setWrapText(true);
        lblError.setMaxWidth(Double.MAX_VALUE);
        lblError.getStyleClass().add("mensaje-error");
        dialogo.getDialogPane().setContent(
                crearFormularioReparacion(dpFecha, txtMotivo, txtImporte, lblError));
        Button botonGuardar = (Button) dialogo.getDialogPane().lookupButton(guardar);
        botonGuardar.addEventFilter(ActionEvent.ACTION, evento -> {
            if (!validarReparacion(dpFecha, txtMotivo, txtImporte, lblError)) {
                // Se mantiene abierto el diálogo para que el usuario corrija los campos.
                evento.consume();
            }
        });
        dialogo.setResultConverter(boton -> boton == guardar
                ? new Reparacion(dpFecha.getValue(), txtMotivo.getText(),
                Double.parseDouble(txtImporte.getText().trim().replace(",", ".")))
                : null);
        return dialogo;
    }

    /** Organiza campos y mensaje en columnas con ancho suficiente para envolver avisos. */
    private GridPane crearFormularioReparacion(DatePicker dpFecha, TextField txtMotivo,
                                                TextField txtImporte, Label lblError) {
        GridPane formulario = new GridPane();
        formulario.setHgap(12);
        formulario.setVgap(12);
        formulario.setPadding(new Insets(16));
        // El ancho definido permite que los avisos largos ocupen varias líneas.
        formulario.setPrefWidth(560);
        ColumnConstraints columnaEtiquetas = new ColumnConstraints(100);
        ColumnConstraints columnaCampos = new ColumnConstraints(420);
        columnaCampos.setHgrow(Priority.ALWAYS);
        columnaCampos.setFillWidth(true);
        formulario.getColumnConstraints().addAll(columnaEtiquetas, columnaCampos);
        txtMotivo.setPromptText("Motivo de la reparación");
        txtImporte.setPromptText("Importe en euros");
        formulario.add(new Label("Fecha *"), 0, 0);
        formulario.add(dpFecha, 1, 0);
        formulario.add(new Label("Motivo *"), 0, 1);
        formulario.add(txtMotivo, 1, 1);
        formulario.add(new Label("Importe *"), 0, 2);
        formulario.add(txtImporte, 1, 2);
        formulario.add(lblError, 0, 3, 2, 1);
        return formulario;
    }

    /** Comprueba todos los campos y presenta juntos los errores encontrados. */
    private boolean validarReparacion(DatePicker dpFecha, TextField txtMotivo,
                                       TextField txtImporte, Label lblError) {
        lblError.setText("");
        txtMotivo.getStyleClass().remove("campo-error");
        txtImporte.getStyleClass().remove("campo-error");
        dpFecha.getStyleClass().remove("campo-error");
        StringBuilder errores = new StringBuilder();

        // Se validan los tres datos antes de decidir si se puede guardar.
        if (dpFecha.getValue() == null || dpFecha.getValue().isAfter(LocalDate.now())) {
            marcarError(dpFecha);
            errores.append("Indica una fecha válida que no sea futura. ");
        }
        if (txtMotivo.getText().isBlank() || txtMotivo.getText().trim().length() > 100) {
            marcarError(txtMotivo);
            errores.append("El motivo es obligatorio y admite hasta 100 caracteres. ");
        }
        if (!esImporteValido(txtImporte.getText())) {
            marcarError(txtImporte);
            errores.append("El importe debe ser un número mayor que cero. ");
        }
        lblError.setText(errores.toString().trim());
        return errores.isEmpty();
    }

    /** Acepta coma o punto decimal y descarta importes no finitos o no positivos. */
    private boolean esImporteValido(String texto) {
        if (texto == null || texto.isBlank()) {
            return false;
        }
        try {
            // Double.parseDouble solo entiende punto, por eso se normaliza la coma.
            double importe = Double.parseDouble(texto.trim().replace(",", "."));
            return Double.isFinite(importe) && importe > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /** Aplica el estilo de error una sola vez al control. */
    private void marcarError(javafx.scene.control.Control campo) {
        if (!campo.getStyleClass().contains("campo-error")) {
            campo.getStyleClass().add("campo-error");
        }
    }

    /** Vuelve a la pantalla principal. */
    @FXML
    private void onVolverClick() throws IOException {
        SceneNavigator.navigateTo("main-view.fxml", "Gestión de vehículos");
    }
}
