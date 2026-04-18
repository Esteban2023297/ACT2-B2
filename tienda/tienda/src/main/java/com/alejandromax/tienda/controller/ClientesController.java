package com.alejandromax.tienda.controller;

import com.alejandromax.tienda.entity.Clientes;
import com.alejandromax.tienda.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clientes")
public class ClientesController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping("/tabla")
    public String listar(Model model) {
        model.addAttribute("clientes", clienteService.listarTodos());
        model.addAttribute("cliente", new Clientes());
        return "clientes";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("cliente") Clientes clientes) {
        clienteService.guardar(clientes);
        return "redirect:/clientes/tabla";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("clientes", clienteService.listarTodos());
        model.addAttribute("cliente", clienteService.buscarPorId(id));
        return "clientes";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        clienteService.eliminar(id);
        return "redirect:/clientes/tabla";
    }
}