package org.example.examenjavafxautoplus;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class Data {
    private static final ObservableList<Vehiculo> vehiculos = crearVehiculos();

    private Data() {
    }

    /** Devuelve la lista local compartida de vehículos. */
    public static ObservableList<Vehiculo> getVehiculos() {
        return vehiculos;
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
