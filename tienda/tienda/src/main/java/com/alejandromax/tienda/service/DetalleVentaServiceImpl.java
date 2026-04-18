package com.alejandromax.tienda.service;

import com.alejandromax.tienda.entity.DetalleVenta;
import com.alejandromax.tienda.repository.DetalleVentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DetalleVentaServiceImpl implements DetalleVentaService {

    @Autowired
    private DetalleVentaRepository detalleRepository;

    @Override
    public List<DetalleVenta> listarTodos() {
        return detalleRepository.findAll();
    }

    @Override
    public void guardar(DetalleVenta detalle) {
        detalleRepository.save(detalle);
    }

    @Override
    public void eliminar(Integer id) {
        detalleRepository.deleteById(id);
    }
}