package com.sena.beautycore.repositoryes;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.beautycore.models.catalogo.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Byte> {

    /**
     * Repositorio JPA para gestionar las operaciones CRUD sobre la entidad
     * Categoria.
     */
    boolean existsByNombCategoria(String nombCategoria);

    // Busca una categoria por su nombre exacto
    Optional<Categoria> findByNombCategoria(String nombCategoria);


    // Cambia List<Categoria> por Optional<Categoria> aquí:
    Optional<Categoria> findByNombCategoriaIgnoreCase(String nombCategoria);

}
