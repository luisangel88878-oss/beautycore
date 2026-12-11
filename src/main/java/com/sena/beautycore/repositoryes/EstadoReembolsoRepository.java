package com.sena.beautycore.repositoryes;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sena.beautycore.models.devoluciones.EstadoReembolso;
import java.util.Optional;

public interface EstadoReembolsoRepository extends JpaRepository<EstadoReembolso, Integer> {
    Optional<EstadoReembolso> findByNombre(String nombre);
}

