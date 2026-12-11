package com.sena.beautycore.repositoryes;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.beautycore.models.auth.UsuarioAuth;

public interface UsuarioAuthRepository extends JpaRepository<UsuarioAuth, Long> {

    // Ya existía: verifica si el nombre de usuario (correo) está tomado
    boolean existsByUser(String user);

    // NUEVO: buscar las credenciales por nombre de usuario (lo usa el login)
    Optional<UsuarioAuth> findByUser(String user);

    // NUEVO: verificar si un usuario ya tiene credenciales
    boolean existsByUsuario_Id(Long usuarioId);
}


