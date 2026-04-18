package com.alejandromax.tienda.service;

import com.alejandromax.tienda.entity.Clientes;
import com.alejandromax.tienda.repository.ClientesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClientesRepository clienteRepository;

    @Override
    public List<Clientes> listarTodos() {
        return clienteRepository.findAll();
    }

    @Override
    public Clientes buscarPorId(Integer id) {
        return clienteRepository.findById(id).orElse(null);
    }

    @Override
    public void guardar(Clientes cliente) {
        clienteRepository.save(cliente);
    }

    @Override
    public void eliminar(Integer id) {
        clienteRepository.deleteById(id);
    }
}