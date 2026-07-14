package com.huellitas.huellitass.service;

import com.huellitas.huellitass.model.Mascota;
import com.huellitas.huellitass.repository.MascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MascotaService {

    @Autowired
    private MascotaRepository mascotaRepository;

    public List<Mascota> listar() {
        return mascotaRepository.findAll();
    }

    public void agregar(Mascota mascota) {
        mascotaRepository.save(mascota);
    }

    public void actualizar(Mascota mascota) {
        mascotaRepository.save(mascota);
    }

    public Mascota buscarPorId(Long id) {
        return mascotaRepository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        mascotaRepository.deleteById(id);
    }

    // --- ESTE ES EL MÉTODO NUEVO PARA EL PANEL DEL USUARIO ---
  public List<Mascota> buscarPorPropietario(String username) {
    // Pasamos el username (que es el email) al repositorio
    return mascotaRepository.findByClienteEmail(username);
}
}