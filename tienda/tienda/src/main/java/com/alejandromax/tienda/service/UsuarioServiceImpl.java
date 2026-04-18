package com.alejandromax.tienda.service;

import com.alejandromax.tienda.entity.Usuario;
import com.alejandromax.tienda.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    @Override
    public void crear(Usuario usuario) {
        usuarioRepository.save(usuario);
    }

    @Override
    public Usuario obtenerPorId(Integer id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        usuarioRepository.deleteById(id);
    }
    @Override
    public List<Usuario> buscar(String criterio) {
        return usuarioRepository.findByNombreUsuarioContainingIgnoreCase(criterio);
    }
    @Override
    public void actualizar(Integer id, Usuario usuarioActualizado) {
        Usuario usuarioExistente = usuarioRepository.findById(id).orElse(null);
        if (usuarioExistente != null) {
            usuarioExistente.setUsername(usuarioActualizado.getUsername());
            usuarioExistente.setNombreUsuario(usuarioActualizado.getNombreUsuario());
            usuarioExistente.setApellidoUsuario(usuarioActualizado.getApellidoUsuario());
            usuarioExistente.setEdadUsuario(usuarioActualizado.getEdadUsuario());
            usuarioExistente.setEmail(usuarioActualizado.getEmail());
            usuarioExistente.setRol(usuarioActualizado.getRol());
            usuarioExistente.setEstado(usuarioActualizado.getEstado());

            if (usuarioActualizado.getPassword() != null && !usuarioActualizado.getPassword().isEmpty()) {
                usuarioExistente.setPassword(usuarioActualizado.getPassword());
            }

            usuarioRepository.save(usuarioExistente);
        }
    }
}