package com.huellitas.huellitass.controller;

import com.huellitas.huellitass.model.Usuario;
import com.huellitas.huellitass.repository.UsuarioRepository;
import com.huellitas.huellitass.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.time.LocalDate;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ADMIN')")
public class AdminController {

    @Autowired private ClienteService clienteService;
    @Autowired private MascotaService mascotaService;
    @Autowired private CitaService citaService;
    @Autowired private VeterinariosService veterinarioService;
    @Autowired private UsuarioRepository usuarioRepo;

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        String username = authentication.getName();
        Usuario admin = usuarioRepo.findByUsername(username).orElse(new Usuario());
        
        model.addAttribute("nombreAdmin", admin.getNombreCompleto() != null ? admin.getNombreCompleto() : "Admin");
        model.addAttribute("totalClientes", clienteService.listar() != null ? clienteService.listar().size() : 0);
        model.addAttribute("totalMascotas", mascotaService.listar() != null ? mascotaService.listar().size() : 0);
        model.addAttribute("totalVeterinarios", veterinarioService.listar() != null ? veterinarioService.listar().size() : 0);
        
        String fechaHoy = LocalDate.now().toString();
        model.addAttribute("citasHoy", citaService.buscarPorFecha(fechaHoy));
        
        return "inicio/inicio"; 
    }
}