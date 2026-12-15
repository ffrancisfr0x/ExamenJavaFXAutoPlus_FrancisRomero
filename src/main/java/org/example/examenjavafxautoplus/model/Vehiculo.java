package org.example.examenjavafxautoplus.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

public class Vehiculo {
    /** Tipos de vehículo admitidos por la aplicación. */
    public static final List<String> TIPOS = List.of("Turismo", "Furgoneta", "Moto");

    private final String matricula;
    private final String tipo;
    private final LocalDate fechaMatriculacion;
    private final String propietario;
    private final String telefono;
    private final ObservableList<Reparacion> reparaciones;

    /** Crea un vehículo con sus datos y reparaciones. */
    public Vehiculo(String matricula, String tipo, LocalDate fechaMatriculacion,
                    String propietario, String telefono, List<Reparacion> reparaciones) {
        if (matricula == null || !matricula.trim().matches("(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d-]{1,10}")) {
            throw new IllegalArgumentException("La matrícula debe tener letras y números y un máximo de 10 caracteres.");
        }
        if (tipo == null || !TIPOS.contains(tipo.trim())) {
            throw new IllegalArgumentException("El tipo de vehículo no es válido.");
        }
        if (fechaMatriculacion != null && fechaMatriculacion.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de matriculación no puede estar en el futuro.");
        }
        if (propietario == null || propietario.trim().length() > 100
                || !propietario.trim().matches("[\\p{L}\\p{M} .'-]{2,100}")
                || !propietario.matches(".*[\\p{L}].*")) {
            throw new IllegalArgumentException("El propietario debe tener un nombre válido de hasta 100 caracteres.");
        }
        if (telefono != null && (!telefono.isBlank()
                && (!telefono.trim().matches("\\d+") || telefono.trim().length() > 15))) {
            throw new IllegalArgumentException("El teléfono solo admite hasta 15 números.");
        }
        if (reparaciones == null) {
            throw new IllegalArgumentException("La lista de reparaciones no puede ser nula.");
        }
        for (Reparacion reparacion : reparaciones) {
            if (reparacion == null) {
                throw new IllegalArgumentException("La lista no puede contener reparaciones nulas.");
            }
        }

        this.matricula = matricula.trim().toUpperCase(Locale.ROOT);
        this.tipo = tipo.trim();
        this.fechaMatriculacion = fechaMatriculacion;
        this.propietario = propietario.trim();
        this.telefono = telefono == null ? "" : telefono.trim();
        this.reparaciones = FXCollections.observableArrayList(reparaciones);
    }

    /** Devuelve la matrícula del vehículo. */
    public String getMatricula() {
        return matricula;
    }

    /** Devuelve el tipo del vehículo. */
    public String getTipo() {
        return tipo;
    }

    /** Devuelve la fecha de matriculación, si se indicó. */
    public LocalDate getFechaMatriculacion() {
        return fechaMatriculacion;
    }

    /** Devuelve el nombre del propietario. */
    public String getPropietario() {
        return propietario;
    }

    /** Devuelve el teléfono del propietario, si se indicó. */
    public String getTelefono() {
        return telefono;
    }

    /** Devuelve las reparaciones del vehículo. */
    public ObservableList<Reparacion> getReparaciones() {
        return reparaciones;
    }

    /** Añade una reparación al historial del vehículo. */
    public void agregarReparacion(Reparacion reparacion) {
        if (reparacion == null) {
            throw new IllegalArgumentException("La reparación no puede ser nula.");
        }
        reparaciones.add(reparacion);
    }
}
