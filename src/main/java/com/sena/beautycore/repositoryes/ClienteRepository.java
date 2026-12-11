package com.sena.beautycore.repositoryes;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.beautycore.models.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
