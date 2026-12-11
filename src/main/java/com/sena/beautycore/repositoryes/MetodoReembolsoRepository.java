package com.sena.beautycore.repositoryes;
import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.beautycore.models.devoluciones.MetodoReembolso;

import java.util.List;

public interface MetodoReembolsoRepository extends JpaRepository<MetodoReembolso, Integer> {

    // Listar métodos de reembolso activos
    List<MetodoReembolso> findByActTrue();

}

