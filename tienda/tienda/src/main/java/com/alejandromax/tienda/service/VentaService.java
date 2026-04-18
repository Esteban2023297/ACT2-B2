package com.alejandromax.tienda.service;

import com.alejandromax.tienda.entity.Venta;
import java.util.List;

public interface VentaService {
    List<Venta> listarTodas();
    void guardar(Venta venta);
    void eliminar(Integer id);
}