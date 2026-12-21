package com.daw.volttrack.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

// Una fila de la tabla/grafica de 7 dias; sus valores proceden de una matriz double[][].
public class FilaSemana {
    private final String dia;
    private final double casaKwh;
    private final double publicaKwh;
    private final double alturaCasa;
    private final double alturaPublica;

    public FilaSemana(LocalDate fecha, double casaKwh, double publicaKwh, double maximo) {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("EEE dd", new Locale("es", "ES"));
        this.dia = fecha.format(formato).replace(".", "");
        this.casaKwh = casaKwh;
        this.publicaKwh = publicaKwh;
        this.alturaCasa = casaKwh > 0 ? Math.max(6, casaKwh * 100 / maximo) : 0;
        this.alturaPublica = publicaKwh > 0 ? Math.max(6, publicaKwh * 100 / maximo) : 0;
    }

    public String getDia() { return dia; }
    public double getCasaKwh() { return casaKwh; }
    public double getPublicaKwh() { return publicaKwh; }
    public double getAlturaCasa() { return alturaCasa; }
    public double getAlturaPublica() { return alturaPublica; }
}
