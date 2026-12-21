package com.daw.volttrack.service;

import com.daw.volttrack.model.FilaSemana;
import com.daw.volttrack.model.Recarga;
import com.daw.volttrack.model.RecargaCasa;
import com.daw.volttrack.model.RecargaPublica;
import com.daw.volttrack.model.Resumen;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class RecargaService {
    private final AtomicLong contadorIds = new AtomicLong(1);

    // FUNCION + STRING + EXCEPCIONES: procesa el formulario y devuelve un objeto.
    public Recarga crear(String tipo, String fechaTexto, String lugarTexto,
                         String energiaTexto, String precioTexto, String conexionTexto) {
        if (tipo == null || (!tipo.equals("casa") && !tipo.equals("publica"))) {
            throw new IllegalArgumentException("Selecciona un tipo de recarga válido.");
        }

        String lugar = limpiarLugar(lugarTexto);
        LocalDate fecha;
        try {
            fecha = LocalDate.parse(fechaTexto);
        } catch (DateTimeParseException | NullPointerException ex) {
            throw new IllegalArgumentException("Indica una fecha válida.");
        }
        if (fecha.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha no puede ser futura.");
        }

        double energia = leerDecimal(energiaTexto, "Los kWh", 0.01, 300);
        double precio = leerDecimal(precioTexto, "El precio por kWh", 0, 5);
        double conexion = 0;
        if (tipo.equals("publica")) {
            conexion = (conexionTexto == null || conexionTexto.isBlank())
                    ? 0 : leerDecimal(conexionTexto, "La tarifa fija", 0, 100);
        }

        long id = contadorIds.getAndIncrement();
        if (tipo.equals("casa")) {
            return new RecargaCasa(id, fecha, lugar, energia, precio, false);
        }
        return new RecargaPublica(id, fecha, lugar, energia, precio, conexion, false);
    }

    private String limpiarLugar(String texto) {
        if (texto == null) {
            throw new IllegalArgumentException("Escribe un lugar.");
        }
        // Metodos de String: trim, length, substring, toUpperCase y toLowerCase.
        String lugar = texto.trim().replaceAll("\\s+", " ");
        if (lugar.length() < 3 || lugar.length() > 45) {
            throw new IllegalArgumentException("El lugar debe tener entre 3 y 45 caracteres.");
        }
        return lugar.substring(0, 1).toUpperCase() + lugar.substring(1);
    }

    private double leerDecimal(String texto, String nombre, double minimo, double maximo) {
        try {
            double valor = Double.parseDouble(texto.trim().replace(',', '.'));
            if (!Double.isFinite(valor) || valor < minimo || valor > maximo) {
                throw new IllegalArgumentException(nombre + " debe estar entre " + minimo + " y " + maximo + ".");
            }
            return valor;
        } catch (NullPointerException | NumberFormatException ex) {
            throw new IllegalArgumentException(nombre + " debe ser un número válido.");
        }
    }

    // ESTRUCTURA DINAMICA: copia y filtra el ArrayList. No modifica el original.
    public List<Recarga> filtrarYOrdenar(List<Recarga> recargas, String texto, String orden) {
        String busqueda = texto == null ? "" : texto.trim().toLowerCase();
        List<Recarga> resultado = new ArrayList<>();
        for (Recarga recarga : recargas) {
            if (recarga.getLugar().toLowerCase().contains(busqueda)
                    || recarga.getTipo().toLowerCase().contains(busqueda)) {
                resultado.add(recarga);
            }
        }

        // POO: métodos de ordenación con Comparator.
        switch (orden == null ? "" : orden) {
            case "coste" -> resultado.sort(Comparator.comparingDouble(Recarga::calcularCoste).reversed());
            case "energia" -> resultado.sort(Comparator.comparingDouble(Recarga::getEnergiaKwh).reversed());
            case "antiguas" -> resultado.sort(Comparator.comparing(Recarga::getFecha)
                    .thenComparingLong(Recarga::getId));
            default -> resultado.sort(Comparator.comparing(Recarga::getFecha).reversed()
                    .thenComparing(Comparator.comparingLong(Recarga::getId).reversed()));
        }
        return resultado;
    }

    public Resumen calcularResumen(List<Recarga> recargas) {
        double energia = 0;
        double coste = 0;
        // POLIMORFISMO: a cada tipo se le llama igual, pero calcula diferente.
        for (Recarga recarga : recargas) {
            energia += recarga.getEnergiaKwh();
            coste += recarga.calcularCoste();
        }
        return new Resumen(recargas.size(), energia, coste);
    }

    // MATRIZ: 7 filas (últimos 7 días) x 2 columnas (casa y pública).
    public List<FilaSemana> obtenerSemana(List<Recarga> recargas, LocalDate hoy) {
        double[][] matriz = new double[7][2];
        for (Recarga recarga : recargas) {
            long dias = ChronoUnit.DAYS.between(recarga.getFecha(), hoy);
            if (dias >= 0 && dias < 7) {
                int fila = 6 - (int) dias;
                int columna = recarga.getTipoClave().equals("casa") ? 0 : 1;
                matriz[fila][columna] += recarga.getEnergiaKwh();
            }
        }
        double maximo = 1;
        for (int i = 0; i < matriz.length; i++) {
            maximo = Math.max(maximo, Math.max(matriz[i][0], matriz[i][1]));
        }

        List<FilaSemana> semana = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            semana.add(new FilaSemana(hoy.minusDays(6 - i), matriz[i][0], matriz[i][1], maximo));
        }
        return semana;
    }

    // Datos de demostración: solo se crean al abrir por primera vez una sesión.
    public List<Recarga> crearEjemplos(LocalDate hoy) {
        List<Recarga> ejemplos = new ArrayList<>();
        ejemplos.add(new RecargaCasa(contadorIds.getAndIncrement(), hoy.minusDays(6), "Garaje de casa", 26, 0.15, true));
        ejemplos.add(new RecargaPublica(contadorIds.getAndIncrement(), hoy.minusDays(5), "Centro comercial", 37, 0.39, 0.50, true));
        ejemplos.add(new RecargaCasa(contadorIds.getAndIncrement(), hoy.minusDays(4), "Garaje de casa", 32, 0.15, true));
        ejemplos.add(new RecargaCasa(contadorIds.getAndIncrement(), hoy.minusDays(3), "Garaje de casa", 21, 0.15, true));
        ejemplos.add(new RecargaPublica(contadorIds.getAndIncrement(), hoy.minusDays(2), "Área de servicio", 44, 0.49, 0, true));
        ejemplos.add(new RecargaCasa(contadorIds.getAndIncrement(), hoy.minusDays(1), "Garaje de casa", 35, 0.15, true));
        ejemplos.add(new RecargaCasa(contadorIds.getAndIncrement(), hoy, "Garaje de casa", 30, 0.15, true));
        return ejemplos;
    }
}
