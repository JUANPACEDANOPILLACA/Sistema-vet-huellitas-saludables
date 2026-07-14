package com.huellitas.huellitass.repository;

import com.huellitas.huellitass.model.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MascotaRepository extends JpaRepository<Mascota, Long> {
    // Buscamos la mascota cuyo cliente tenga el email igual al username del login
    List<Mascota> findByClienteEmail(String email);
}