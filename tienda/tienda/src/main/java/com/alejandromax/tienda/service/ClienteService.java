package com.alejandromax.tienda.service;

import com.alejandromax.tienda.entity.Clientes;
import java.util.List;

public interface ClienteService {
    List<Clientes> listarTodos();
    Clientes buscarPorId(Integer id);
    void guardar(Clientes cliente);
    void eliminar(Integer id);
}