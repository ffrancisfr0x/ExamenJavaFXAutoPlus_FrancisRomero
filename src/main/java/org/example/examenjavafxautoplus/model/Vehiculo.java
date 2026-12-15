package org.example.examenjavafxautoplus.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

/** Representa un vehículo y su historial observable de reparaciones. */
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
        // Las reglas se comprueban también aquí para proteger el modelo aunque no se use el formulario.
        // Se normaliza la matrícula antes de validarla para admitir minúsculas.
        if (matricula == null || !matricula.trim().toUpperCase(Locale.ROOT).matches("\\d{4}[A-Z]{3}")) {
            throw new IllegalArgumentException("La matrícula debe tener 4 números seguidos de 3 letras (ejemplo: 2468GHI).");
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
        if (telefono != null && !telefono.isBlank()
                && !telefono.trim().matches("[0-9]{9}")) {
            throw new IllegalArgumentException("El teléfono debe tener exactamente 9 dígitos.");
        }
        if (reparaciones == null) {
            throw new IllegalArgumentException("La lista de reparaciones no puede ser nula.");
        }
        // Una reparación nula rompería el historial al mostrar sus datos en la tabla.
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
        // La lista observable permite actualizar la tabla de la ficha al añadir reparaciones.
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
