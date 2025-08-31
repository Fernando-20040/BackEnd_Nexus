package com.nexusempai.dao;

import com.nexusempai.entity.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface RolRepository extends JpaRepository<Rol, Long> {

    // Buscar rol por nombre (ejemplo: "ADMIN", "USER")
    Optional<Rol> findByNombre(String nombre);
}