package com.huellitas.huellitass.controller;

import com.huellitas.huellitass.model.Cliente;
import com.huellitas.huellitass.model.Usuario;
import com.huellitas.huellitass.repository.UsuarioRepository;
import com.huellitas.huellitass.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clientes")
// Solo ADMIN puede acceder a cualquier método de este controlador
@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ADMIN')") 
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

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
        model.addAttribute("clientes", clienteService.listar());
        return "clientes/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Authentication authentication, Model model) {
        agregarNombreAdmin(authentication, model);
        model.addAttribute("cliente", new Cliente());
        return "clientes/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Cliente cliente) {
        if (cliente.getId() == null || cliente.getId() == 0) {
            clienteService.agregar(cliente);
        } else {
            clienteService.actualizar(cliente);
        }
        return "redirect:/clientes/lista";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Authentication authentication, Model model) {
        agregarNombreAdmin(authentication, model);
        model.addAttribute("cliente", clienteService.buscarPorId(id));
        return "clientes/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        clienteService.eliminar(id);
        return "redirect:/clientes/lista";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam("nombre") String nombre, Authentication authentication, Model model) {
        agregarNombreAdmin(authentication, model);
        java.util.List<Cliente> resultado = clienteService.listar().stream()
                .filter(c -> c.getNombreCompleto() != null &&
                        c.getNombreCompleto().toLowerCase().contains(nombre.toLowerCase()))
                .collect(java.util.stream.Collectors.toList());

        model.addAttribute("clientes", resultado);
        return "clientes/lista";
    }
}