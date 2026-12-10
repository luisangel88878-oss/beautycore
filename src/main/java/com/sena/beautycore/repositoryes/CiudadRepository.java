package com.sena.beautycore.repositoryes;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.beautycore.models.Ciudad;

public interface CiudadRepository extends JpaRepository <Ciudad, String>{

    // Método para obtener todas las ciudades de un departamento específico
    List<Ciudad> findByBarrioCodigo(String codigo);

}
