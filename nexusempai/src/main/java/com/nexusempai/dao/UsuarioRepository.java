package com.nexusempai.dao;


import com.nexusempai.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Buscar usuario por email (útil para login)
    Optional<Usuario> findByEmail(String email);

    // Verificar si ya existe un email registrado
    boolean existsByEmail(String email);
}