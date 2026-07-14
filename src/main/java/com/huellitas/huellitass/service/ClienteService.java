package com.huellitas.huellitass.service;

import com.huellitas.huellitass.model.Cliente;
import com.huellitas.huellitass.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }

    public void agregar(Cliente cliente) {
        clienteRepository.save(cliente);
    }

    public void actualizar(Cliente cliente) {
        clienteRepository.save(cliente); // save hace un insert si el id es nulo/0, o un update si el id ya existe
    }

    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        clienteRepository.deleteById(id);
    }
}