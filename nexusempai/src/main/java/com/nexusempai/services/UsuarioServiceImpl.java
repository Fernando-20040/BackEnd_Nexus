package com.nexusempai.services;

import com.nexusempai.dao.RolRepository;
import com.nexusempai.dao.UsuarioRepository;
import com.nexusempai.entity.Rol;
import com.nexusempai.entity.Usuario;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository,
                              RolRepository rolRepository,
                              PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    @Override
    public Usuario guardarUsuario(Usuario usuario) {
        // 1) password
        if (usuario.getPassword() != null && !usuario.getPassword().isBlank()) {
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        }

        // 2) Rol ÚNICO (ADMIN o USER). Tomamos el primero del payload y lo ADJUNTAMOS desde BD.
        Rol rolAdjunto = null;
        if (usuario.getRoles() != null && !usuario.getRoles().isEmpty()) {
            Rol r = usuario.getRoles().iterator().next();
            if (r.getId() != null) {
                rolAdjunto = rolRepository.getReferenceById(r.getId());
            } else if (r.getNombre() != null) {
                rolAdjunto = rolRepository.findByNombre(r.getNombre())
                        .orElseThrow(() -> new IllegalArgumentException("Rol no existe: " + r.getNombre()));
            }
        }
        usuario.setRoles(rolAdjunto == null ? Set.of() : Set.of(rolAdjunto));

        return usuarioRepository.save(usuario);
    }

    @Override
    public Optional<Usuario> actualizarUsuario(Long id, Usuario dato) {
        return usuarioRepository.findById(id).map(u -> {
            u.setNombre(dato.getNombre());
            u.setEmail(dato.getEmail());
            u.setActivo(dato.isActivo());

            if (dato.getPassword() != null && !dato.getPassword().isBlank()) {
                u.setPassword(passwordEncoder.encode(dato.getPassword()));
            }

            // actualizar rol (único)
            if (dato.getRoles() != null && !dato.getRoles().isEmpty()) {
                Rol r = dato.getRoles().iterator().next();
                Rol rolAdj = (r.getId() != null)
                        ? rolRepository.getReferenceById(r.getId())
                        : rolRepository.findByNombre(r.getNombre())
                          .orElseThrow(() -> new IllegalArgumentException("Rol no existe: " + r.getNombre()));
                u.setRoles(Set.of(rolAdj));
            }

            return usuarioRepository.save(u);
        });
    }

    @Override
    public boolean eliminarUsuario(Long id) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
