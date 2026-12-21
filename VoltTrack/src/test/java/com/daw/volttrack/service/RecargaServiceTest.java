package com.daw.volttrack.service;

import com.daw.volttrack.model.FilaSemana;
import com.daw.volttrack.model.Recarga;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RecargaServiceTest {
    private final RecargaService servicio = new RecargaService();

    @Test
    void aceptaComasYCalculaRecargaEnCasa() {
        Recarga r = servicio.crear("casa", LocalDate.now().toString(), "  mi garaje  ", "20,5", "0,15", "0");
        assertEquals("Mi garaje", r.getLugar());
        assertEquals(3.075, r.calcularCoste(), 0.0001);
    }

    @Test
    void recargaPublicaIncluyeTarifaFija() {
        Recarga r = servicio.crear("publica", LocalDate.now().toString(), "punto rápido", "40", "0.4", "0.5");
        assertEquals(16.5, r.calcularCoste(), 0.0001);
    }

    @Test
    void rechazaNumerosInvalidos() {
        assertThrows(IllegalArgumentException.class,
                () -> servicio.crear("casa", LocalDate.now().toString(), "Mi garaje", "hola", "0.15", "0"));
        assertThrows(IllegalArgumentException.class,
                () -> servicio.crear("casa", LocalDate.now().toString(), "Mi garaje", "-3", "0.15", "0"));
        assertThrows(IllegalArgumentException.class,
                () -> servicio.crear("casa", LocalDate.now().plusDays(1).toString(), "Mi garaje", "20", "0.15", "0"));
    }

    @Test
    void matrizSumaLasDosCategoriasDelDia() {
        LocalDate hoy = LocalDate.now();
        List<Recarga> recargas = new ArrayList<>();
        recargas.add(servicio.crear("casa", hoy.toString(), "Mi garaje", "20", "0.15", "0"));
        recargas.add(servicio.crear("casa", hoy.toString(), "Mi garaje", "10", "0.15", "0"));
        recargas.add(servicio.crear("publica", hoy.toString(), "Centro comercial", "15", "0.4", "0"));
        List<FilaSemana> semana = servicio.obtenerSemana(recargas, hoy);
        assertEquals(7, semana.size());
        assertEquals(30, semana.get(6).getCasaKwh(), 0.0001);
        assertEquals(15, semana.get(6).getPublicaKwh(), 0.0001);
    }

    @Test
    void ordenaPorMayorCoste() {
        LocalDate hoy = LocalDate.now();
        Recarga barata = servicio.crear("casa", hoy.toString(), "Mi garaje", "10", "0.15", "0");
        Recarga cara = servicio.crear("publica", hoy.toString(), "Centro comercial", "30", "0.5", "1");
        List<Recarga> ordenadas = servicio.filtrarYOrdenar(List.of(barata, cara), "", "coste");
        assertEquals(cara.getId(), ordenadas.get(0).getId());
    }
}
