package com.huellitas.huellitass.service;

import com.huellitas.huellitass.model.Servicio;
import com.huellitas.huellitass.repository.ServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServicioService {

    @Autowired
    private ServicioRepository servicioRepository;

    public List<Servicio> listar() {
        return servicioRepository.findAll();
    }

    public void agregar(Servicio s) {
        servicioRepository.save(s);
    }

    public void actualizar(Servicio s) {
        servicioRepository.save(s);
    }

    public Servicio buscarPorId(Long id) {
        return servicioRepository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        servicioRepository.deleteById(id);
    }
}