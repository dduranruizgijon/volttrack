package com.daw.volttrack.model;

import java.time.LocalDate;

// Clase padre: contiene los atributos y metodos comunes.
public abstract class Recarga implements Calculable {
    private final long id;
    private final LocalDate fecha;
    private final String lugar;
    private final double energiaKwh;
    private final double precioKwh;
    private final boolean ejemplo;

    public Recarga(long id, LocalDate fecha, String lugar, double energiaKwh,
                   double precioKwh, boolean ejemplo) {
        this.id = id;
        this.fecha = fecha;
        this.lugar = lugar;
        this.energiaKwh = energiaKwh;
        this.precioKwh = precioKwh;
        this.ejemplo = ejemplo;
    }

    public long getId() { return id; }
    public LocalDate getFecha() { return fecha; }
    public String getLugar() { return lugar; }
    public double getEnergiaKwh() { return energiaKwh; }
    public double getPrecioKwh() { return precioKwh; }
    public boolean isEjemplo() { return ejemplo; }

    public abstract String getTipo();
    public abstract String getTipoClave();

    // El getter ayuda a que Thymeleaf muestre el coste calculado.
    public double getCoste() { return calcularCoste(); }
}
