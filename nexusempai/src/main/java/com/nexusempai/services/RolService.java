package com.nexusempai.services;

import com.nexusempai.entity.Rol;

import java.util.List;
import java.util.Optional;

public interface RolService {
    List<Rol> listarRoles();
    Optional<Rol> buscarPorId(Long id);
    Optional<Rol> buscarPorNombre(String nombre);
    Rol guardarRol(Rol rol);
    Optional<Rol> actualizarRol(Long id, Rol rol);
    boolean eliminarRol(Long id);
}