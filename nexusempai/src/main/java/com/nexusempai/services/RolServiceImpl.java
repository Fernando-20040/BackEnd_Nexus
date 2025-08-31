package com.nexusempai.services;

import com.nexusempai.dao.RolRepository;
import com.nexusempai.entity.Rol;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RolServiceImpl implements RolService {

    private final RolRepository rolRepository;

    public RolServiceImpl(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    @Override
    public List<Rol> listarRoles() { return rolRepository.findAll(); }

    @Override
    public Optional<Rol> buscarPorId(Long id) { return rolRepository.findById(id); }

    @Override
    public Optional<Rol> buscarPorNombre(String nombre) { return rolRepository.findByNombre(nombre); }

    @Override
    public Rol guardarRol(Rol rol) { return rolRepository.save(rol); }

    @Override
    public Optional<Rol> actualizarRol(Long id, Rol rol) {
        return rolRepository.findById(id).map(r -> {
            r.setNombre(rol.getNombre());
            r.setPermisos(rol.getPermisos());
            return rolRepository.save(r);
        });
    }

    @Override
    public boolean eliminarRol(Long id) {
        if (rolRepository.existsById(id)) { rolRepository.deleteById(id); return true; }
        return false;
    }
}