package com.huellitas.huellitass.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.huellitas.huellitass.model.Mascota;
import com.huellitas.huellitass.model.Usuario;
import com.huellitas.huellitass.repository.UsuarioRepository;
import com.huellitas.huellitass.service.MascotaService;
import com.huellitas.huellitass.service.ClienteService;
import com.huellitas.huellitass.service.GeminiService;
import com.huellitas.huellitass.service.EmailService;

@Controller
@RequestMapping("/mascotas")
@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ADMIN')")
public class MascotaController {

    @Autowired private MascotaService mascotaService;
    @Autowired private ClienteService clienteService;
    @Autowired private GeminiService geminiService;
    @Autowired private EmailService emailService;
    @Autowired private UsuarioRepository usuarioRepo; // Necesario para el nombre del Admin

    // Método auxiliar para cargar el nombre del admin
    private void agregarNombreAdmin(Authentication auth, Model model) {
        String username = auth.getName();
        Usuario admin = usuarioRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        model.addAttribute("nombreAdmin", admin.getNombreCompleto());
    }

    @GetMapping("/lista")
    public String listar(Authentication authentication, Model model) {
        agregarNombreAdmin(authentication, model);
        model.addAttribute("mascotas", mascotaService.listar());
        return "mascotas/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Authentication authentication, Model model) {
        agregarNombreAdmin(authentication, model);
        model.addAttribute("mascota", new Mascota());
        model.addAttribute("clientes", clienteService.listar());
        return "mascotas/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Mascota mascota) {
        if (mascota.getId() == null || mascota.getId() == 0) {
            mascotaService.agregar(mascota);
        } else {
            mascotaService.actualizar(mascota);
        }
        return "redirect:/mascotas/lista";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Authentication authentication, Model model) {
        agregarNombreAdmin(authentication, model);
        model.addAttribute("mascota", mascotaService.buscarPorId(id));
        model.addAttribute("clientes", clienteService.listar());
        return "mascotas/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        mascotaService.eliminar(id);
        return "redirect:/mascotas/lista";
    }

    @GetMapping("/enviar-plan/{id}")
    public String procesarPlan(@PathVariable Long id) {
        Mascota m = mascotaService.buscarPorId(id);
        if (m.getCliente() != null && m.getCliente().getEmail() != null) {
            String prompt = "Genera un plan de salud veterinario para " + m.getNombre() +
                            ", que es de raza " + m.getRaza() + ". Sé profesional, empático y preventivo. " +
                            "Dirígete al dueño como cliente de la veterinaria Huellitas Saludables.";
            
            String plan = geminiService.generarContenido(prompt);
            emailService.enviarCorreo(m.getCliente().getEmail(), "Plan de Salud - Huellitas Saludables", plan);
        }
        return "redirect:/mascotas/lista";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam("nombre") String nombre, Authentication authentication, Model model) {
        agregarNombreAdmin(authentication, model);
        java.util.List<Mascota> resultado = mascotaService.listar().stream()
                .filter(m -> m.getNombre() != null &&
                        m.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .collect(java.util.stream.Collectors.toList());
        model.addAttribute("mascotas", resultado);
        return "mascotas/lista";
    }
}