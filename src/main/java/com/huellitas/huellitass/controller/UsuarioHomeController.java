package com.huellitas.huellitass.controller;

import com.huellitas.huellitass.model.Usuario;
import com.huellitas.huellitass.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UsuarioHomeController {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @GetMapping("/home-usuario")
    public String homeUsuario(Authentication auth, Model model) {
        // Obtenemos el nombre completo desde la BD para que el menú superior no se vea vacío
        String username = auth.getName();
        Usuario usuario = usuarioRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        model.addAttribute("nombreAdmin", usuario.getNombreCompleto()); // Usamos 'nombreAdmin' para que coincida con tu navbar
        model.addAttribute("username", username);
        
        return "usuario/home";
    }
}