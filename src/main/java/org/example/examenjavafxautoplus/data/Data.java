package org.example.examenjavafxautoplus.data;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.examenjavafxautoplus.model.Reparacion;
import org.example.examenjavafxautoplus.model.Vehiculo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class Data {
    private static final ObservableList<Vehiculo> vehiculos = crearVehiculos();
    private static final ObservableList<Vehiculo> vehiculosVista =
            FXCollections.unmodifiableObservableList(vehiculos);

    private Data() {
    }

    /** Devuelve la lista local compartida de vehículos. */
    public static ObservableList<Vehiculo> getVehiculos() {
        return vehiculosVista;
    }

    /** Comprueba si ya existe un vehículo con la matrícula indicada. */
    public static boolean existeMatricula(String matricula) {
        if (matricula == null || matricula.isBlank()) {
            return false;
        }
        for (Vehiculo vehiculo : vehiculos) {
            if (vehiculo.getMatricula().equalsIgnoreCase(matricula.trim())) {
                return true;
            }
        }
        return false;
    }

    /** Añade un vehículo nuevo si su matrícula todavía no está registrada. */
    public static void agregarVehiculo(Vehiculo vehiculo) {
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo.");
        }
        if (existeMatricula(vehiculo.getMatricula())) {
            throw new IllegalArgumentException("Ya existe un vehículo con esa matrícula.");
        }
        vehiculos.add(vehiculo);
    }

    /** Quita un vehículo de la lista local. */
    public static void eliminarVehiculo(Vehiculo vehiculo) {
        vehiculos.remove(vehiculo);
    }

    private static ObservableList<Vehiculo> crearVehiculos() {
        ObservableList<Vehiculo> lista = FXCollections.observableArrayList();
        lista.add(new Vehiculo(
                "1234ABC",
                "Turismo",
                LocalDate.of(2018, 6, 20),
                "Javier Ortega",
                "600555666",
                List.of(
                        new Reparacion(LocalDate.of(2025, 2, 14), "Cambio de frenos",
                                new BigDecimal("180.50")),
                        new Reparacion(LocalDate.of(2025, 3, 2), "Revisión pre-ITV",
                                new BigDecimal("65.00")))));
        lista.add(new Vehiculo(
                "5678DEF",
                "Furgoneta",
                LocalDate.of(2021, 9, 12),
                "Lucía Martín",
                "611222333",
                List.of()));

        List<Reparacion> reparacionesMoto = new ArrayList<>();
        reparacionesMoto.add(new Reparacion(LocalDate.of(2025, 1, 18), "Cambio de aceite",
                new BigDecimal("45.00")));
        lista.add(new Vehiculo(
                "2468GHI",
                "Moto",
                null,
                "Carlos Ruiz",
                "622333444",
                reparacionesMoto));
        return lista;
    }
}
