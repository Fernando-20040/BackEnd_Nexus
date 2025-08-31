package com.nexusempai.services;

import com.nexusempai.entity.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {
    List<Usuario> listarUsuarios();
    Optional<Usuario> buscarPorId(Long id);
    Optional<Usuario> buscarPorEmail(String email);
    Usuario guardarUsuario(Usuario usuario);            // encripta password
    Optional<Usuario> actualizarUsuario(Long id, Usuario usuario); // re-encripta si cambia
    boolean eliminarUsuario(Long id);
}