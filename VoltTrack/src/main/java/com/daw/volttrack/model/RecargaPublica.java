package com.daw.volttrack.model;

import java.time.LocalDate;

public class RecargaPublica extends Recarga {
    private final double tarifaConexion;

    public RecargaPublica(long id, LocalDate fecha, String lugar, double energiaKwh,
                          double precioKwh, double tarifaConexion, boolean ejemplo) {
        super(id, fecha, lugar, energiaKwh, precioKwh, ejemplo);
        this.tarifaConexion = tarifaConexion;
    }

    public double getTarifaConexion() { return tarifaConexion; }

    @Override
    public double calcularCoste() {
        return getEnergiaKwh() * getPrecioKwh() + tarifaConexion;
    }

    @Override
    public String getTipo() { return "Pública"; }

    @Override
    public String getTipoClave() { return "publica"; }
}
