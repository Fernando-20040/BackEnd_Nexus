package com.nexusempai.controllers;

import com.nexusempai.entity.Permiso;
import com.nexusempai.services.PermisoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/permisos")
public class PermisoController {

    private final PermisoService permisoService;

    public PermisoController(PermisoService permisoService) {
        this.permisoService = permisoService;
    }

    // Listar todos los permisos
    @GetMapping
    public List<Permiso> listarPermisos() {
        return permisoService.listarPermisos();
    }

    // Obtener permiso por id
    @GetMapping("/{id}")
    public ResponseEntity<Permiso> obtenerPermiso(@PathVariable Long id) {
        return permisoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Crear permiso
    @PostMapping
    public Permiso crearPermiso(@RequestBody Permiso permiso) {
        return permisoService.guardarPermiso(permiso);
    }

    // Actualizar permiso
    @PutMapping("/{id}")
    public ResponseEntity<Permiso> actualizarPermiso(@PathVariable Long id, @RequestBody Permiso permiso) {
        return permisoService.actualizarPermiso(id, permiso)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Eliminar permiso
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPermiso(@PathVariable Long id) {
        if (permisoService.eliminarPermiso(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}