package com.sena.beautycore.repositoryes;



import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.beautycore.models.auth.UsuarioAuth;

public interface UsuarioAuthRepository extends JpaRepository <UsuarioAuth, Long> {

    boolean existsByUser(String user);
}


