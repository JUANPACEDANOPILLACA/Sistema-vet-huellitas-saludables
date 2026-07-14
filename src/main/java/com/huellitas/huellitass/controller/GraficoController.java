package com.huellitas.huellitass.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.huellitas.huellitass.service.CitaService;
import com.huellitas.huellitass.service.ServicioService;

@Controller
@RequestMapping("/graficos")
@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ADMIN')")
public class GraficoController {

    @Autowired
    private CitaService citaService;
    @Autowired
    private ServicioService servicioService;

    @GetMapping("/citas-por-estado")
    public String citasPorEstado(Model model) {
        model.addAttribute("pendientes", citaService.contarPorEstado("Pendiente"));
        model.addAttribute("confirmadas", citaService.contarPorEstado("Confirmada"));
        model.addAttribute("canceladas", citaService.contarPorEstado("Cancelada"));
        return "graficos/citas-por-estado";
    }

    @Autowired
    private com.huellitas.huellitass.repository.CitaRepository citaRepository;

    @GetMapping("/servicios-populares")
    public String serviciosPopulares(Model model) {
        java.util.List<Object[]> datos = citaRepository.obtenerServiciosPopulares();

        java.util.List<String> nombres = new java.util.ArrayList<>();
        java.util.List<Long> cantidades = new java.util.ArrayList<>();

        for (Object[] fila : datos) {
            nombres.add((String) fila[0]); 
            cantidades.add((Long) fila[1]); 
        }

        model.addAttribute("nombresPopulares", nombres);
        model.addAttribute("cantidadesPopulares", cantidades);

        model.addAttribute("servicios", servicioService.listar());
        return "graficos/servicios-populares";
    }
}
