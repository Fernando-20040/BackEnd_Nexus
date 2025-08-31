package com.nexusempai;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.nexusempai.dao.UsuarioRepository;
import com.nexusempai.entity.Permiso;
import com.nexusempai.entity.Rol;
import com.nexusempai.entity.Usuario;
import com.nexusempai.services.PermisoService;
import com.nexusempai.services.RolService;
import com.nexusempai.services.UsuarioService;

import java.util.HashSet;
import java.util.Set;

@SpringBootApplication
public class NexuSempaiApplication {

    public static void main(String[] args) {
        SpringApplication.run(NexuSempaiApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(RolService rolService,
                               PermisoService permisoService,
                               UsuarioService usuarioService,
                               UsuarioRepository usuarioRepository,
                               PasswordEncoder encoder) {
        return args -> {
            // Permisos base
            Permiso pCrear = permisoService.buscarPorNombre("USUARIOS_CREAR").orElseGet(() -> {
                Permiso p = new Permiso();
                p.setNombre("USUARIOS_CREAR");
                return permisoService.guardarPermiso(p);
            });

            Permiso pEditar = permisoService.buscarPorNombre("USUARIOS_EDITAR").orElseGet(() -> {
                Permiso p = new Permiso();
                p.setNombre("USUARIOS_EDITAR");
                return permisoService.guardarPermiso(p);
            });

            Permiso pEliminar = permisoService.buscarPorNombre("USUARIOS_ELIMINAR").orElseGet(() -> {
                Permiso p = new Permiso();
                p.setNombre("USUARIOS_ELIMINAR");
                return permisoService.guardarPermiso(p);
            });

            // Roles base
            Rol admin = rolService.buscarPorNombre("ADMIN").orElseGet(() -> {
                Rol r = new Rol();
                r.setNombre("ADMIN");
                r.setPermisos(new HashSet<>(Set.of(pCrear, pEditar, pEliminar)));
                return rolService.guardarRol(r);
            });

            Rol user = rolService.buscarPorNombre("USER").orElseGet(() -> {
                Rol r = new Rol();
                r.setNombre("USER");
                r.setPermisos(new HashSet<>()); // sin permisos por defecto
                return rolService.guardarRol(r);
            });

            // Usuario admin por defecto
            if (usuarioRepository.findByEmail("admin@nexusempai.com").isEmpty()) {
                Usuario u = new Usuario();
                u.setNombre("Admin");
                u.setEmail("admin@nexusempai.com");
                u.setPassword("admin123"); // se encripta en UsuarioService
                u.setActivo(true);
                u.setRoles(Set.of(admin));
                usuarioService.guardarUsuario(u);
            }
        };
    }
}
