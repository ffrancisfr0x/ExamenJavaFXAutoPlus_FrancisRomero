package org.example.examenjavafxautoplus;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Reparacion {
    private final LocalDate fecha;
    private final String motivo;
    private final BigDecimal importe;

    /** Crea una reparación con fecha, motivo e importe. */
    public Reparacion(LocalDate fecha, String motivo, BigDecimal importe) {
        this.fecha = fecha;
        this.motivo = motivo;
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
