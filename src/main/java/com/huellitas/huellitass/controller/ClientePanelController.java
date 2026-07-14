package com.huellitas.huellitass.controller;

import com.huellitas.huellitass.model.Usuario;
import com.huellitas.huellitass.repository.UsuarioRepository;
import com.huellitas.huellitass.service.MascotaService;
import com.huellitas.huellitass.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/usuario")
@PreAuthorize("hasAnyAuthority('USER', 'ROLE_USER')")
public class ClientePanelController {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private MascotaService mascotaService;

    @Autowired
    private CitaService citaService;

    // Método privado auxiliar para mostrar el nombre en el menú
    private void agregarNombreUsuario(Authentication auth, Model model) {
        String username = auth.getName();
        Usuario usuario = usuarioRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        model.addAttribute("nombreAdmin", usuario.getNombreCompleto());
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        agregarNombreUsuario(auth, model);
        return "usuario/dashboard";
    }

    @GetMapping("/mascotas")
    public String misMascotas(Authentication auth, Model model) {
        agregarNombreUsuario(auth, model);
        model.addAttribute("mascotas", mascotaService.buscarPorPropietario(auth.getName()));
        return "usuario/mascotas";
    }

    @GetMapping("/citas")
    public String misCitas(Authentication auth, Model model) {
        agregarNombreUsuario(auth, model);
        // Filtrar citas por el email del usuario logueado
        model.addAttribute("citas", citaService.buscarCitasPorPropietario(auth.getName()));
        return "usuario/citas";
    }

    @GetMapping("/perfil")
    public String miPerfil(Authentication auth, Model model) {
        agregarNombreUsuario(auth, model);
        // Agregamos las mascotas al perfil
        model.addAttribute("mascotas", mascotaService.buscarPorPropietario(auth.getName()));
        return "usuario/perfil";
    }
}