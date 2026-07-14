package com.huellitas.huellitass.repository;

import com.huellitas.huellitass.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
}