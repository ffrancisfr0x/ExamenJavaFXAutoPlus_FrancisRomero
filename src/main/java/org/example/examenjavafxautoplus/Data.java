package org.example.examenjavafxautoplus;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public final class Data {
    private static final ObservableList<Vehiculo> vehiculos = FXCollections.observableArrayList();
    private static final ObservableList<Reparacion> reparaciones = FXCollections.observableArrayList();

    private Data() {
    }

    /** Devuelve la lista local compartida de vehículos. */
    public static ObservableList<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    /** Devuelve la lista local compartida de reparaciones. */
    public static ObservableList<Reparacion> getReparaciones() {
        return reparaciones;
    }
}
