package com.huellitas.huellitass.service;

import com.huellitas.huellitass.model.Cita;
import com.huellitas.huellitass.repository.CitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CitaService {

    @Autowired
    private CitaRepository citaRepository;

    public List<Cita> listar() {
        return citaRepository.findAll();
    }

    // Método solicitado para el panel del usuario
    public List<Cita> buscarCitasPorPropietario(String email) {
        return citaRepository.findByClienteEmail(email);
    }

    public void agregar(Cita cita) {
        citaRepository.save(cita);
    }

    public void actualizar(Cita cita) {
        citaRepository.save(cita);
    }

    public Cita buscarPorId(int id) {
        return citaRepository.findById(id).orElse(null);
    }

    public void eliminar(int id) {
        citaRepository.deleteById(id);
    }

    public List<Cita> buscarPorFecha(String fecha) {
        return citaRepository.findByFecha(fecha);
    }

    public long contarPorEstado(String estado) {
        return citaRepository.countByEstado(estado);
    }
}