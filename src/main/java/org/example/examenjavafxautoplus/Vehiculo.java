package org.example.examenjavafxautoplus;

import java.time.LocalDate;
import java.util.List;

public class Vehiculo {
    private final String matricula;
    private final String tipo;
    private final LocalDate fechaMatriculacion;
    private final String propietario;
    private final String telefono;
    private final List<Reparacion> reparaciones;

    /** Crea un vehículo con sus datos y reparaciones. */
    public Vehiculo(String matricula, String tipo, LocalDate fechaMatriculacion,
                    String propietario, String telefono, List<Reparacion> reparaciones) {
        this.matricula = matricula;
        this.tipo = tipo;
        this.fechaMatriculacion = fechaMatriculacion;
        this.propietario = propietario;
        this.telefono = telefono;
        this.reparaciones = reparaciones;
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
    public List<Reparacion> getReparaciones() {
        return reparaciones;
    }
}
