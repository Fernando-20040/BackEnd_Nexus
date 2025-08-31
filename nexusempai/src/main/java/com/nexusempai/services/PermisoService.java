package com.nexusempai.services;

import com.nexusempai.entity.Permiso;

import java.util.List;
import java.util.Optional;

public interface PermisoService {
    List<Permiso> listarPermisos();
    Optional<Permiso> buscarPorId(Long id);
    Optional<Permiso> buscarPorNombre(String nombre);
    Permiso guardarPermiso(Permiso permiso);
    Optional<Permiso> actualizarPermiso(Long id, Permiso permiso);
    boolean eliminarPermiso(Long id);
}