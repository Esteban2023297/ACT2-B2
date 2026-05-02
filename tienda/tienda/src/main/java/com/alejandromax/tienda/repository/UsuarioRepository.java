package com.alejandromax.tienda.repository;

import com.alejandromax.tienda.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    List<Usuario> findByNombreUsuarioContainingIgnoreCase(String nombreUsuario);

    boolean existsByEmail(String email);
}