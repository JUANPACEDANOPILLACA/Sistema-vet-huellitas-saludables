package com.huellitas.huellitass.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.huellitas.huellitass.model.Cita;
import com.huellitas.huellitass.model.Usuario;
import com.huellitas.huellitass.model.Servicio;
import com.huellitas.huellitass.repository.CitaRepository;
import com.huellitas.huellitass.repository.UsuarioRepository;
import com.huellitas.huellitass.service.*;

@Controller
@RequestMapping("/citas")
@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ADMIN')")
public class CitaController {

    @Autowired private CitaService citaService;
    @Autowired private ClienteService clienteService;
    @Autowired private MascotaService mascotaService;
    @Autowired private VeterinariosService veterinarioService;
    @Autowired private ServicioService servicioService;
    @Autowired private CitaRepository citaRepository;
    @Autowired private UsuarioRepository usuarioRepo;

    // Método auxiliar para obtener el nombre del admin desde Spring Security
    private void agregarNombreAdmin(Authentication auth, Model model) {
        String username = auth.getName();
        Usuario admin = usuarioRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        model.addAttribute("nombreAdmin", admin.getNombreCompleto());
    }

    @GetMapping("/lista")
    public String listar(Authentication authentication, Model model) {
        agregarNombreAdmin(authentication, model);
        model.addAttribute("citas", citaRepository.obtenerCitasResumenDTO());
        return "citas/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Authentication authentication, Model model) {
        agregarNombreAdmin(authentication, model);
        model.addAttribute("cita", new Cita());
        model.addAttribute("clientes", clienteService.listar());
        model.addAttribute("mascotas", mascotaService.listar());
        model.addAttribute("veterinarios", veterinarioService.listar());
        model.addAttribute("servicios", servicioService.listar());
        return "citas/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Cita cita) {
        Servicio servicio = servicioService.buscarPorId((long) cita.getIdServicio());

        if (servicio != null) {
            String[] partes = cita.getHoraInicio().split(":");
            int hora = Integer.parseInt(partes[0]);
            int minuto = Integer.parseInt(partes[1]);
            int totalMinutos = hora * 60 + minuto + servicio.getDuracionMinutos();
            cita.setHoraFinEstimada(String.format("%02d:%02d", totalMinutos / 60, totalMinutos % 60));
        }

        if (cita.getIdCita() == 0)
            citaService.agregar(cita);
        else
            citaService.actualizar(cita);

        return "redirect:/citas/lista";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Authentication authentication, Model model) {
        agregarNombreAdmin(authentication, model);
        model.addAttribute("cita", citaService.buscarPorId(id));
        model.addAttribute("clientes", clienteService.listar());
        model.addAttribute("mascotas", mascotaService.listar());
        model.addAttribute("veterinarios", veterinarioService.listar());
        model.addAttribute("servicios", servicioService.listar());
        return "citas/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        citaService.eliminar(id);
        return "redirect:/citas/lista";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam String fecha, Authentication authentication, Model model) {
        agregarNombreAdmin(authentication, model);
        model.addAttribute("citas", citaService.buscarPorFecha(fecha));
        return "citas/lista";
    }
}