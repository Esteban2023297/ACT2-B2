package com.alejandromax.tienda.service;

import com.alejandromax.tienda.entity.Producto;
import java.util.List;

public interface ProductoService {
    List<Producto> obtenerTodos();
    void guardar(Producto producto);
    Producto obtenerPorId(Integer id);
    void eliminar(Integer id);
}