package com.huellitas.huellitass.controller;

import com.huellitas.huellitass.model.Usuario;
import com.huellitas.huellitass.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder; // Importante
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class LoginController {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private PasswordEncoder passwordEncoder; // Inyectamos el componente para encriptar

    @GetMapping("/login")
    public String mostrarLogin() {
        return "auth/login";
    }

    @GetMapping("/registro")
    public String mostrarRegistro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "auth/registro";
    }

    @PostMapping("/registro")
    public String registrarUsuario(@ModelAttribute Usuario usuario) {
        // 1. Encriptamos la contraseña usando BCrypt antes de guardar
        String passEncriptado = passwordEncoder.encode(usuario.getPassword());
        usuario.setPassword(passEncriptado);
        
        // 2. Asignamos un rol por defecto. 
        // Nota: En la BD guarda solo "USER", Spring Security le pone el ROLE_ automáticamente
        usuario.setRol("USER"); 
        
        usuarioRepo.save(usuario);
        return "redirect:/auth/login?registrado=true";
    }
}