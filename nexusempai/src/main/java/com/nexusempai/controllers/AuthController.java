package com.nexusempai.controllers;

import com.nexusempai.entity.Rol;
import com.nexusempai.entity.Usuario;
import com.nexusempai.services.RolService;
import com.nexusempai.services.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UsuarioService usuarioService;
    private final RolService rolService;

    public AuthController(UsuarioService usuarioService, RolService rolService) {
        this.usuarioService = usuarioService;
        this.rolService = rolService;
    }

    // Registro simple: crea usuario con rol USER por defecto
    @PostMapping("/register")
    public ResponseEntity<Usuario> register(@RequestBody Usuario usuario) {
        // asignar rol USER si existe
        rolService.buscarPorNombre("USER").ifPresent(r -> usuario.getRoles().add(r));
        Usuario creado = usuarioService.guardarUsuario(usuario);
        // password no se devuelve gracias a @JsonProperty(WRITE_ONLY)
        return ResponseEntity.ok(creado);
    }

    // Ver perfil autenticado (con Basic Auth)
    @GetMapping("/me")
    public ResponseEntity<?> me(@AuthenticationPrincipal User user) {
        if (user == null) return ResponseEntity.status(401).build();
        return ResponseEntity.ok(user);
    }
}