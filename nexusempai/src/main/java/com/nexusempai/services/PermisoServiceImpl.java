package com.nexusempai.services;

import com.nexusempai.dao.PermisoRepository;
import com.nexusempai.entity.Permiso;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PermisoServiceImpl implements PermisoService {

    private final PermisoRepository permisoRepository;

    public PermisoServiceImpl(PermisoRepository permisoRepository) {
        this.permisoRepository = permisoRepository;
    }

    @Override
    public List<Permiso> listarPermisos() { return permisoRepository.findAll(); }

    @Override
    public Optional<Permiso> buscarPorId(Long id) { return permisoRepository.findById(id); }

    @Override
    public Optional<Permiso> buscarPorNombre(String nombre) { return permisoRepository.findByNombre(nombre); }

    @Override
    public Permiso guardarPermiso(Permiso permiso) { return permisoRepository.save(permiso); }

    @Override
    public Optional<Permiso> actualizarPermiso(Long id, Permiso permiso) {
        return permisoRepository.findById(id).map(p -> {
            p.setNombre(permiso.getNombre());
            return permisoRepository.save(p);
        });
    }

    @Override
    public boolean eliminarPermiso(Long id) {
        if (permisoRepository.existsById(id)) { permisoRepository.deleteById(id); return true; }
        return false;
    }
}