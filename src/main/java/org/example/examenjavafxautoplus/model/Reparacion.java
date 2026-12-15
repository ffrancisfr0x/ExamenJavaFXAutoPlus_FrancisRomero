package org.example.examenjavafxautoplus.model;

import java.time.LocalDate;

/** Representa una reparación asociada al historial de un vehículo. */
public class Reparacion {
    private final LocalDate fecha;
    private final String motivo;
    private final Double importe;

    /** Crea una reparación con fecha, motivo e importe. */
    public Reparacion(LocalDate fecha, String motivo, Double importe) {
        // Se impiden datos imposibles para mantener válido el historial en memoria.
        // La fecha debe existir y no puede ser posterior al día actual.
        if (fecha == null || fecha.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de reparación debe ser válida y no futura.");
        }
        if (motivo == null || motivo.isBlank() || motivo.trim().length() > 100) {
            throw new IllegalArgumentException("El motivo es obligatorio y no puede superar 100 caracteres.");
        }
        // Se rechazan NaN e infinito porque no son importes monetarios válidos.
        if (importe == null || !Double.isFinite(importe) || importe <= 0) {
            throw new IllegalArgumentException("El importe debe ser mayor que cero.");
        }
        this.fecha = fecha;
        this.motivo = motivo.trim();
        this.importe = importe;
    }

    /** Devuelve la fecha de la reparación. */
    public LocalDate getFecha() {
        return fecha;
    }

    /** Devuelve el motivo de la reparación. */
    public String getMotivo() {
        return motivo;
    }

    /** Devuelve el importe de la reparación en euros. */
    public Double getImporte() {
        return importe;
    }
}
