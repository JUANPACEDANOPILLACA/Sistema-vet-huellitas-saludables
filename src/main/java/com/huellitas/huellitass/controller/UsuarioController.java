package com.huellitas.huellitass.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

import com.huellitas.huellitass.service.GeminiService;
import com.huellitas.huellitass.repository.ServicioRepository;
import com.huellitas.huellitass.model.Servicio;
import java.util.List;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private GeminiService geminiService;

    @Autowired
    private ServicioRepository servicioRepository;

    // Se eliminó el método verDashboard() para evitar conflicto con ClientePanelController
    
    // Esta ruta recibe la consulta de la IA y devuelve la respuesta
    @PostMapping("/ai/consultar")
    public String consultarIA(@RequestParam("consulta") String consulta, Model model) {
        List<Servicio> listaServicios = servicioRepository.findAll();
        String respuesta = geminiService.obtenerAsesoriaIA(consulta, listaServicios);

        model.addAttribute("respuestaIA", respuesta);
        model.addAttribute("consultaOriginal", consulta);

        // Asegúrate de que esta vista exista y sea la correcta para el dashboard
        return "usuario/dashboard"; 
    }
}