package com.alejandromax.tienda.service;

import com.alejandromax.tienda.entity.Usuario;
import java.util.List;

public interface UsuarioService {
    List<Usuario> listarTodos();
    void crear(Usuario usuario);
    Usuario obtenerPorId(Integer id);
    void eliminar(Integer id);
    void actualizar(Integer id, Usuario usuario);
    List<Usuario> buscar(String criterio);
}