package com.nexusempai.dao;

import com.nexusempai.entity.Permiso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface PermisoRepository extends JpaRepository<Permiso, Long> {

    // Buscar permiso por nombre (ejemplo: "CREAR_USUARIO", "EDITAR_USUARIO")
    Optional<Permiso> findByNombre(String nombre);
}