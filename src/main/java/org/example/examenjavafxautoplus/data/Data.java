package org.example.examenjavafxautoplus.data;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.examenjavafxautoplus.model.Reparacion;
import org.example.examenjavafxautoplus.model.Vehiculo;

import java.math.BigDecimal;
import java.time.LocalDate;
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

        lista.add(new Vehiculo(
                "2468GHI",
                "Moto",
                null,
                "Carlos Ruiz",
                "622333444",
                List.of(new Reparacion(LocalDate.of(2025, 1, 18), "Cambio de aceite",
                        new BigDecimal("45.00")))));
        lista.add(new Vehiculo(
                "4321JKL",
                "Turismo",
                LocalDate.of(2016, 4, 8),
                "Marta Sánchez",
                "633444555",
                List.of(new Reparacion(LocalDate.of(2024, 11, 6), "Cambio de batería",
                        new BigDecimal("92.75")))));
        lista.add(new Vehiculo(
                "7890MNP",
                "Furgoneta",
                LocalDate.of(2020, 2, 17),
                "Diego Navarro",
                "644555666",
                List.of()));
        lista.add(new Vehiculo(
                "1357RST",
                "Moto",
                LocalDate.of(2022, 7, 3),
                "Elena García",
                "655666777",
                List.of(new Reparacion(LocalDate.of(2025, 6, 21), "Sustitución de neumático",
                        new BigDecimal("118.00")))));
        lista.add(new Vehiculo(
                "8642VWX",
                "Turismo",
                LocalDate.of(2019, 10, 25),
                "Pablo Fernández",
                "666777888",
                List.of()));
        lista.add(new Vehiculo(
                "9753YZA",
                "Furgoneta",
                null,
                "Nuria López",
                "",
                List.of(new Reparacion(LocalDate.of(2026, 2, 12), "Revisión general",
                        new BigDecimal("145.00")))));
        return lista;
    }
}
