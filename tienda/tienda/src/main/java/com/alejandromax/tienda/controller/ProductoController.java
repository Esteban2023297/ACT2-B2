package com.alejandromax.tienda.controller;

import com.alejandromax.tienda.entity.Producto;
import com.alejandromax.tienda.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping("/tabla")
    public String verTablaProductos(Model model) {
        model.addAttribute("productos", productoService.obtenerTodos());
        return "producto";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarProducto(@PathVariable Integer id) {
        productoService.eliminar(id);
        return "redirect:/productos/tabla";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Integer id, Model model) {
        Producto producto = productoService.obtenerPorId(id);
        model.addAttribute("producto", producto);
        return "producto_form";
    }

    @PostMapping("/guardar")
    public String guardarProducto(@ModelAttribute("producto") Producto producto) {
        // CORRECCIÓN: Usamos true en lugar de 1
        if (producto.getEstado() == null) {
            producto.setEstado(true);
        }
        productoService.guardar(producto);
        return "redirect:/productos/tabla";
    }
}