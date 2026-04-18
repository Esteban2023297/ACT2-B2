package com.alejandromax.tienda.controller;

import com.alejandromax.tienda.entity.Usuario;
import com.alejandromax.tienda.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/register")
    public String mostrarRegistro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "register";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("usuario") Usuario usuario) {
        usuarioService.crear(usuario);
        return "redirect:/usuarios/tabla";
    }

    @GetMapping("/tabla")
    public String verTabla(@RequestParam(value = "buscar", required = false) String buscar, Model model) {
        List<Usuario> usuarios;
        if (buscar != null && !buscar.isEmpty()) {
            usuarios = usuarioService.buscar(buscar);
        } else {
            usuarios = usuarioService.listarTodos();
        }
        model.addAttribute("usuarios", usuarios);
        model.addAttribute("buscar", buscar);
        return "tabla_usuario";
    }

    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Integer id, Model model) {
        Usuario usuario = usuarioService.obtenerPorId(id);
        if (usuario != null) {
            model.addAttribute("usuario", usuario);
            return "register";
        }
        return "redirect:/usuarios/tabla";
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute("usuario") Usuario usuario) {
        usuarioService.actualizar(usuario.getIdUsuario(), usuario);
        return "redirect:/usuarios/tabla";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        usuarioService.eliminar(id);
        return "redirect:/usuarios/tabla";
    }
}