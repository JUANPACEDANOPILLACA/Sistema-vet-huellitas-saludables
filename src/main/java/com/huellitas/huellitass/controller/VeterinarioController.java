package com.huellitas.huellitass.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize; // Import necesario
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.huellitas.huellitass.model.Veterinario;
import com.huellitas.huellitass.model.Usuario;
import com.huellitas.huellitass.repository.UsuarioRepository;
import com.huellitas.huellitass.service.VeterinariosService;

@Controller
@RequestMapping("/veterinarios")
// Blindaje: Solo ADMIN puede acceder a este controlador
@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ADMIN')")
public class VeterinarioController {

    @Autowired
    private VeterinariosService veterinarioService;

    @Autowired
    private UsuarioRepository usuarioRepo;

    private void agregarNombreAdmin(Authentication auth, Model model) {
        String username = auth.getName();
        Usuario admin = usuarioRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        model.addAttribute("nombreAdmin", admin.getNombreCompleto());
    }

    @GetMapping("/lista")
    public String listar(Authentication authentication, Model model) {
        agregarNombreAdmin(authentication, model);
        model.addAttribute("veterinarios", veterinarioService.listar());
        return "veterinarios/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Authentication authentication, Model model) {
        agregarNombreAdmin(authentication, model);
        model.addAttribute("veterinario", new Veterinario());
        return "veterinarios/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Veterinario veterinario) {
        if (veterinario.getId() == null || veterinario.getId() == 0) {
            veterinarioService.agregar(veterinario);
        } else {
            veterinarioService.actualizar(veterinario);
        }
        return "redirect:/veterinarios/lista";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Authentication authentication, Model model) {
        agregarNombreAdmin(authentication, model);
        model.addAttribute("veterinario", veterinarioService.buscarPorId(id));
        return "veterinarios/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        veterinarioService.eliminar(id);
        return "redirect:/veterinarios/lista";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam("nombre") String nombre, Authentication authentication, Model model) {
        agregarNombreAdmin(authentication, model);
        
        java.util.List<Veterinario> resultado = veterinarioService.listar().stream()
                .filter(v -> v.getNombre() != null &&
                        v.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .collect(java.util.stream.Collectors.toList());

        model.addAttribute("veterinarios", resultado);
        return "veterinarios/lista";
    }
}