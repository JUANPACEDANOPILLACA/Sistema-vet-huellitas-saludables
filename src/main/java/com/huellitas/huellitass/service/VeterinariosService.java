package com.huellitas.huellitass.service;

import com.huellitas.huellitass.model.Veterinario;
import com.huellitas.huellitass.repository.VeterinarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VeterinariosService {

    @Autowired
    private VeterinarioRepository veterinarioRepository;

    public List<Veterinario> listar() {
        return veterinarioRepository.findAll();
    }

    public void agregar(Veterinario v) {
        veterinarioRepository.save(v);
    }

    public void actualizar(Veterinario v) {
        veterinarioRepository.save(v);
    }

    public Veterinario buscarPorId(Long id) {
        return veterinarioRepository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        veterinarioRepository.deleteById(id);
    }
}