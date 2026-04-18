package com.alejandromax.tienda.service;

import com.alejandromax.tienda.entity.DetalleVenta;
import java.util.List;

public interface DetalleVentaService {
    List<DetalleVenta> listarTodos();
    void guardar(DetalleVenta detalle);
    void eliminar(Integer id);
}