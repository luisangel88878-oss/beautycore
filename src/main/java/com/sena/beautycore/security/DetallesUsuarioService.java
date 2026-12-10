package com.sena.beautycore.security;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.beautycore.models.Usuario;
import com.sena.beautycore.repositoryes.UsuarioRepository;

// Ajusta al paquete real de tu repositorio


import lombok.RequiredArgsConstructor;

/**
 * Servicio que carga los datos del usuario desde la base de datos para Spring Security.
 */
@Service
@RequiredArgsConstructor
public class DetallesUsuarioService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // ==================================================
        // 1. BUSCAR EL USUARIO POR CORREO ('corr')
        // ==================================================
        Usuario usuario = usuarioRepository.findByCorrIgnoreCase(username)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Usuario no encontrado con el correo: " + username));

        // ==================================================
        // 2. ROLES / AUTORIDADES
        // ==================================================
        // Ajusta este rol si tienes subclases (ej. Cliente, Admin) o un campo/relación de rol
        List<SimpleGrantedAuthority> autoridades = List.of(
                new SimpleGrantedAuthority("ROLE_USER"));

        // ==================================================
        // 3. CONSTRUIR EL USERDETAILS
        // ==================================================
        // Como 'Usuario' aún no expone password ni flags de bloqueo/activo,
        // se deja "{noop}" o el password si lo agregas/heredas; ajusta según tu modelo final
        return User.builder()
                .username(usuario.getCorreo())
                .password("{noop}")
                .authorities(autoridades)
                .disabled(false)
                .accountLocked(false)
                .accountExpired(false)
                .credentialsExpired(false)
                .build();
    }
}