package com.daw.volttrack.model;

import java.time.LocalDate;

public class RecargaCasa extends Recarga {
    public RecargaCasa(long id, LocalDate fecha, String lugar, double energiaKwh,
                       double precioKwh, boolean ejemplo) {
        super(id, fecha, lugar, energiaKwh, precioKwh, ejemplo);
    }

    @Override
    public double calcularCoste() {
        return getEnergiaKwh() * getPrecioKwh();
    }

    @Override
    public String getTipo() { return "Doméstica"; }

    @Override
    public String getTipoClave() { return "casa"; }
}
