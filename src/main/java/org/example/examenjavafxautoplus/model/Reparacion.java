package org.example.examenjavafxautoplus.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Reparacion {
    private final LocalDate fecha;
    private final String motivo;
    private final BigDecimal importe;

    /** Crea una reparación con fecha, motivo e importe. */
    public Reparacion(LocalDate fecha, String motivo, BigDecimal importe) {
        if (fecha == null || fecha.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de reparación debe ser válida y no futura.");
        }
        if (motivo == null || motivo.isBlank() || motivo.trim().length() > 100) {
            throw new IllegalArgumentException("El motivo es obligatorio y no puede superar 100 caracteres.");
        }
        if (importe == null || importe.signum() <= 0) {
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
    public BigDecimal getImporte() {
        return importe;
    }
}
