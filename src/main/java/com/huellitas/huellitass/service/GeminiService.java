package com.huellitas.huellitass.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.huellitas.huellitass.model.Servicio;

import org.springframework.http.*;
import java.util.Map;
import java.util.List;

@Service
public class GeminiService {
    // IMPORTANTE: Reemplaza con tu API KEY de Google AI Studio
    // En lugar de poner la cadena de texto fija
    private final String API_KEY = "\"TU_API_KEY_AQUI\"";
    // Cambia a esta URL más estable
    private final String URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash:generateContent?key="
            + API_KEY;

    public String generarContenido(String prompt) {
        RestTemplate restTemplate = new RestTemplate();

        // Estructura JSON que espera Gemini
        String jsonInput = "{\"contents\":[{\"parts\":[{\"text\":\"" + prompt + "\"}]}]}";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> request = new HttpEntity<>(jsonInput, headers);

        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(URL, request, Map.class);
            var candidates = (java.util.List<?>) response.getBody().get("candidates");
            var firstCandidate = (Map<?, ?>) candidates.get(0);
            var content = (Map<?, ?>) firstCandidate.get("content");
            var parts = (java.util.List<?>) content.get("parts");
            var textPart = (Map<?, ?>) parts.get(0);
            return textPart.get("text").toString();
        } catch (Exception e) {
            return "Error al conectar con la IA: " + e.getMessage();
        }
    }

    public String obtenerAsesoriaIA(String consultaUsuario, List<Servicio> listaServicios) {
        StringBuilder serviciosContexto = new StringBuilder();

        if (listaServicios != null && !listaServicios.isEmpty()) {
            for (Servicio s : listaServicios) {
                // Esto le da a la IA el nombre y precio claro de cada servicio
                serviciosContexto.append("- ").append(s.getNombre())
                        .append(": S/ ").append(s.getPrecio()).append("\n");
            }
        } else {
            serviciosContexto.append("No hay servicios registrados actualmente.");
        }

        String prompt = "Actúa como un asistente experto de la veterinaria 'Huellitas Saludables'. " +
                "El cliente pregunta: '" + consultaUsuario + "'. " +
                "Nuestros servicios disponibles son:\n" + serviciosContexto.toString() +
                "Recomienda el servicio adecuado, explica brevemente por qué y menciona el precio. " +
                "Sé amable y profesional.";

        return generarContenido(prompt);
    } // Usas el método que ya tienes configurado
}
