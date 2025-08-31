package com.nexusempai.security;

import com.nexusempai.dao.UsuarioRepository;
import com.nexusempai.entity.Permiso;
import com.nexusempai.entity.Rol;
import com.nexusempai.entity.Usuario;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public CustomUserDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario u = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + email));

        // Authorities: ROLE_{ROL} + permisos sueltos
        Set<SimpleGrantedAuthority> authorities =
                u.getRoles().stream()
                        .flatMap(rol -> {
                            Set<SimpleGrantedAuthority> fromPerms = rol.getPermisos().stream()
                                    .map(Permiso::getNombre)
                                    .map(SimpleGrantedAuthority::new)
                                    .collect(Collectors.toSet());
                            fromPerms.add(new SimpleGrantedAuthority("ROLE_" + rol.getNombre()));
                            return fromPerms.stream();
                        })
                        .collect(Collectors.toSet());

        return User
                .withUsername(u.getEmail())
                .password(u.getPassword())
                .authorities(authorities)
                .accountLocked(!u.isActivo())
                .disabled(!u.isActivo())
                .build();
    }
}