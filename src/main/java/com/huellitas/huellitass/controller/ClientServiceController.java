package com.huellitas.huellitass.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.huellitas.huellitass.model.Servicio;
import com.huellitas.huellitass.model.Usuario;
import com.huellitas.huellitass.repository.UsuarioRepository;
import com.huellitas.huellitass.service.ServicioService;

@Controller
@RequestMapping("/servicios")
@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ADMIN')")
public class ClientServiceController {

    @Autowired
    private ServicioService servicioService;

    @Autowired
    private UsuarioRepository usuarioRepo;

    // Método auxiliar para obtener el nombre del admin
    private void agregarNombreAdmin(Authentication auth, Model model) {
        String username = auth.getName();
        Usuario admin = usuarioRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        model.addAttribute("nombreAdmin", admin.getNombreCompleto());
    }

    @GetMapping("/lista")
    public String listar(Authentication authentication, Model model) {
        agregarNombreAdmin(authentication, model);
        model.addAttribute("servicios", servicioService.listar());
        return "servicios/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Authentication authentication, Model model) {
        agregarNombreAdmin(authentication, model);
        model.addAttribute("servicio", new Servicio());
        return "servicios/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Servicio servicio) {
        if (servicio.getId() == null || servicio.getId() == 0) {
            servicioService.agregar(servicio);
        } else {
            servicioService.actualizar(servicio);
        }
        return "redirect:/servicios/lista";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Authentication authentication, Model model) {
        agregarNombreAdmin(authentication, model);
        model.addAttribute("servicio", servicioService.buscarPorId(id));
        return "servicios/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        servicioService.eliminar(id);
        return "redirect:/servicios/lista";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam("nombre") String nombre, Authentication authentication, Model model) {
        agregarNombreAdmin(authentication, model);
        
        java.util.List<Servicio> resultado = servicioService.listar().stream()
                .filter(s -> s.getNombre() != null &&
                        s.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .collect(java.util.stream.Collectors.toList());

        model.addAttribute("servicios", resultado);
        return "servicios/lista";
    }
}