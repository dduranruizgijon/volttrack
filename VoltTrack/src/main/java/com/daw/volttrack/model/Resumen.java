package com.daw.volttrack.model;

public class Resumen {
    private final int totalRecargas;
    private final double totalKwh;
    private final double totalCoste;
    private final double costeMedio;

    public Resumen(int totalRecargas, double totalKwh, double totalCoste) {
        this.totalRecargas = totalRecargas;
        this.totalKwh = totalKwh;
        this.totalCoste = totalCoste;
        this.costeMedio = totalRecargas == 0 ? 0 : totalCoste / totalRecargas;
    }

    public int getTotalRecargas() { return totalRecargas; }
    public double getTotalKwh() { return totalKwh; }
    public double getTotalCoste() { return totalCoste; }
    public double getCosteMedio() { return costeMedio; }
}
