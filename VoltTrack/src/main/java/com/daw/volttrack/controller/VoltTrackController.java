package com.daw.volttrack.controller;

import com.daw.volttrack.model.Recarga;
import com.daw.volttrack.service.RecargaService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
public class VoltTrackController {
    private final RecargaService servicio;

    public VoltTrackController(RecargaService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/")
    public String inicio(@RequestParam(defaultValue = "") String buscar,
                         @RequestParam(defaultValue = "recientes") String orden,
                         @CookieValue(value = "volttrack_alias", defaultValue = "") String cookieAlias,
                         HttpSession sesion, Model modelo) {
        List<Recarga> recargas = obtenerRecargas(sesion);
        String alias = "Conductor";
        try {
            if (!cookieAlias.isBlank()) {
                alias = URLDecoder.decode(cookieAlias, StandardCharsets.UTF_8);
            }
        } catch (IllegalArgumentException ex) {
            alias = "Conductor";
        }

        modelo.addAttribute("alias", alias);
        modelo.addAttribute("recargas", servicio.filtrarYOrdenar(recargas, buscar, orden));
        modelo.addAttribute("resumen", servicio.calcularResumen(recargas));
        modelo.addAttribute("semana", servicio.obtenerSemana(recargas, LocalDate.now()));
        modelo.addAttribute("hoy", LocalDate.now());
        modelo.addAttribute("buscar", buscar);
        modelo.addAttribute("orden", orden);
        modelo.addAttribute("acciones", sesion.getAttribute("acciones") == null ? 0 : sesion.getAttribute("acciones"));
        modelo.addAttribute("tieneEjemplos", recargas.stream().anyMatch(Recarga::isEjemplo));
        return "inicio";
    }

    @PostMapping("/recargas")
    public String agregar(@RequestParam String tipo, @RequestParam String fecha,
                          @RequestParam String lugar, @RequestParam String energia,
                          @RequestParam String precio,
                          @RequestParam(defaultValue = "0") String conexion,
                          HttpSession sesion, RedirectAttributes aviso) {
        try {
            Recarga nueva = servicio.crear(tipo, fecha, lugar, energia, precio, conexion);
            obtenerRecargas(sesion).add(nueva);
            incrementarAcciones(sesion);
            aviso.addFlashAttribute("exito", "Recarga añadida correctamente.");
        } catch (IllegalArgumentException ex) {
            aviso.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/";
    }

    @PostMapping("/recargas/{id}/eliminar")
    public String eliminar(@PathVariable long id, HttpSession sesion, RedirectAttributes aviso) {
        boolean eliminada = obtenerRecargas(sesion).removeIf(r -> r.getId() == id);
        if (eliminada) {
            incrementarAcciones(sesion);
            aviso.addFlashAttribute("exito", "Recarga eliminada.");
        } else {
            aviso.addFlashAttribute("error", "No se encontró esa recarga.");
        }
        return "redirect:/";
    }

    @PostMapping("/personalizar")
    public String guardarAlias(@RequestParam String alias, HttpServletResponse respuesta,
                               RedirectAttributes aviso) {
        String nombre = alias == null ? "" : alias.trim().replaceAll("\\s+", " ");
        if (nombre.length() < 2 || nombre.length() > 20) {
            aviso.addFlashAttribute("error", "El apodo debe tener entre 2 y 20 caracteres.");
        } else {
            ResponseCookie cookie = ResponseCookie.from("volttrack_alias",
                            URLEncoder.encode(nombre, StandardCharsets.UTF_8))
                    .httpOnly(true).path("/").sameSite("Lax")
                    .maxAge(Duration.ofDays(30)).build();
            respuesta.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
            aviso.addFlashAttribute("exito", "Apodo guardado en una cookie durante 30 días.");
        }
        return "redirect:/";
    }

    @PostMapping("/reiniciar")
    public String reiniciar(HttpSession sesion, RedirectAttributes aviso) {
        sesion.setAttribute("recargas", new ArrayList<Recarga>());
        incrementarAcciones(sesion);
        aviso.addFlashAttribute("exito", "Historial vacío. Ya puedes añadir tus propias recargas.");
        return "redirect:/";
    }

    @SuppressWarnings("unchecked")
    private List<Recarga> obtenerRecargas(HttpSession sesion) {
        List<Recarga> recargas = (List<Recarga>) sesion.getAttribute("recargas");
        if (recargas == null) {
            recargas = servicio.crearEjemplos(LocalDate.now());
            sesion.setAttribute("recargas", recargas);
            sesion.setAttribute("acciones", 0);
        }
        return recargas;
    }

    private void incrementarAcciones(HttpSession sesion) {
        Integer acciones = (Integer) sesion.getAttribute("acciones");
        sesion.setAttribute("acciones", acciones == null ? 1 : acciones + 1);
    }
}
