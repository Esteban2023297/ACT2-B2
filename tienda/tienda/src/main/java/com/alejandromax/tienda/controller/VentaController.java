package com.alejandromax.tienda.controller;

import com.alejandromax.tienda.entity.Venta;
import com.alejandromax.tienda.service.VentaService;
import com.alejandromax.tienda.service.UsuarioService;
import com.alejandromax.tienda.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/venta")
public class VentaController {

    @Autowired private VentaService ventaService;
    @Autowired private UsuarioService usuarioService;
    @Autowired private ClienteService clienteService;

    @GetMapping("/tabla")
    public String listarVentas(Model model) {
        model.addAttribute("ventas", ventaService.listarTodas());
        model.addAttribute("usuarios", usuarioService.listarTodos());
        model.addAttribute("clientes", clienteService.listarTodos());
        model.addAttribute("venta", new Venta());
        return "venta";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("venta") Venta venta) {
        ventaService.guardar(venta);
        return "redirect:/ventas/tabla";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Integer id) {
        ventaService.eliminar(id);
        return "redirect:/ventas/tabla";
    }
}