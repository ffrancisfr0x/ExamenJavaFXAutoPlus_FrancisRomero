package org.example.examenjavafxautoplus.controller;

import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import org.example.examenjavafxautoplus.SceneNavigator;
import org.example.examenjavafxautoplus.data.Data;
import org.example.examenjavafxautoplus.model.Reparacion;
import org.example.examenjavafxautoplus.model.Vehiculo;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Locale;
import java.util.function.Predicate;

/** Controla el listado, los filtros, el resumen y las acciones principales. */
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
    private Label lblCantidadVehiculos;
    @FXML
    private Label lblCantidadTurismos;
    @FXML
    private Label lblCantidadFurgonetas;
    @FXML
    private Label lblCantidadMotos;
    @FXML
    private Label lblTotalFacturado;

    @FXML
    private void initialize() {
        configurarColumnas();
        configurarFiltros();
        configurarResumen();
        // Sin una fila seleccionada no tiene sentido abrir ficha ni borrar.
        btnBorrar.disableProperty().bind(
                tablaVehiculos.getSelectionModel().selectedItemProperty().isNull());
        btnFicha.disableProperty().bind(
                tablaVehiculos.getSelectionModel().selectedItemProperty().isNull());
    }

    /** Enlaza las columnas con los getters del modelo y reparte el ancho disponible. */
    private void configurarColumnas() {
        tablaVehiculos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        colMatricula.setCellValueFactory(new PropertyValueFactory<>("matricula"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colPropietario.setCellValueFactory(new PropertyValueFactory<>("propietario"));
    }

    /** Combina búsqueda parcial de matrícula y filtro de tipo en una lista ordenable. */
    private void configurarFiltros() {
        cbTipo.setItems(FXCollections.observableArrayList("Todos"));
        cbTipo.getItems().addAll(Vehiculo.TIPOS);
        cbTipo.setValue("Todos");

        FilteredList<Vehiculo> vehiculosFiltrados = new FilteredList<>(Data.getVehiculos());
        // El binding vuelve a evaluar el filtro al cambiar el texto o el tipo.
        vehiculosFiltrados.predicateProperty().bind(Bindings.createObjectBinding(() -> {
            String matricula = txtBuscarMatricula.getText().trim().toUpperCase(Locale.ROOT);
            String tipo = cbTipo.getValue();
            // La matrícula se normaliza para que la búsqueda no dependa de mayúsculas.
            return (Predicate<Vehiculo>) vehiculo ->
                    vehiculo.getMatricula().toUpperCase(Locale.ROOT).contains(matricula)
                            && (tipo == null || tipo.equals("Todos") || vehiculo.getTipo().equals(tipo));
        }, txtBuscarMatricula.textProperty(), cbTipo.valueProperty()));

        SortedList<Vehiculo> vehiculosOrdenados = new SortedList<>(vehiculosFiltrados);
        vehiculosOrdenados.comparatorProperty().bind(tablaVehiculos.comparatorProperty());
        tablaVehiculos.setItems(vehiculosOrdenados);
    }

    /** Enlaza el resumen a la lista para actualizarlo tras altas o bajas. */
    private void configurarResumen() {
        // Los bindings mantienen los contadores actualizados al cambiar la lista observable.
        lblCantidadVehiculos.textProperty().bind(Bindings.createStringBinding(
                () -> "Vehículos: " + Data.getVehiculos().size(), Data.getVehiculos()));
        lblCantidadTurismos.textProperty().bind(Bindings.createStringBinding(
                () -> "Turismos: " + contarTipo("Turismo"), Data.getVehiculos()));
        lblCantidadFurgonetas.textProperty().bind(Bindings.createStringBinding(
                () -> "Furgonetas: " + contarTipo("Furgoneta"), Data.getVehiculos()));
        lblCantidadMotos.textProperty().bind(Bindings.createStringBinding(
                () -> "Motos: " + contarTipo("Moto"), Data.getVehiculos()));
        lblTotalFacturado.textProperty().bind(Bindings.createStringBinding(
                () -> "Facturado: " + String.format(Locale.forLanguageTag("es-ES"),
                        "%.2f €", calcularTotalFacturado().doubleValue()),
                Data.getVehiculos()));
    }

    /** Cuenta cuántos vehículos hay del tipo indicado. */
    private long contarTipo(String tipo) {
        long cantidad = 0;
        for (Vehiculo vehiculo : Data.getVehiculos()) {
            if (vehiculo.getTipo().equals(tipo)) {
                cantidad++;
            }
        }
        return cantidad;
    }

    /** Suma el importe de todas las reparaciones de todos los vehículos. */
    private BigDecimal calcularTotalFacturado() {
        BigDecimal total = BigDecimal.ZERO;
        for (Vehiculo vehiculo : Data.getVehiculos()) {
            for (Reparacion reparacion : vehiculo.getReparaciones()) {
                // BigDecimal.valueOf evita acumular directamente errores binarios de Double.
                total = total.add(BigDecimal.valueOf(reparacion.getImporte()));
            }
        }
        return total;
    }

    /** Abre la pantalla para dar de alta un vehículo. */
    @FXML
    private void onAltaClick() throws IOException {
        SceneNavigator.navigateTo("alta-view.fxml", "Alta de vehículo");
    }

    /** Abre la pantalla de ficha del vehículo seleccionado. */
    @FXML
    private void onFichaClick() throws IOException {
        Vehiculo vehiculo = tablaVehiculos.getSelectionModel().getSelectedItem();
        if (vehiculo != null) {
            abrirFicha(vehiculo);
        }
    }

    /** Abre la ficha al hacer doble clic en una fila del listado. */
    @FXML
    private void onVehiculoDobleClick(MouseEvent evento) throws IOException {
        if (evento.getClickCount() == 2) {
            Vehiculo vehiculo = tablaVehiculos.getSelectionModel().getSelectedItem();
            if (vehiculo != null) {
                abrirFicha(vehiculo);
            }
        }
    }

    /** Carga la ficha y le entrega el vehículo que se seleccionó en la tabla. */
    private void abrirFicha(Vehiculo vehiculo) throws IOException {
        FichaController controlador = SceneNavigator.navigateTo(
                "ficha-view.fxml", "Ficha del vehículo");
        // La vista necesita el vehículo seleccionado para mostrar su información.
        controlador.mostrarVehiculo(vehiculo);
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
        // Solo se modifica la lista si el usuario confirma explícitamente.
        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            Data.eliminarVehiculo(vehiculo);
        }
    }
}
