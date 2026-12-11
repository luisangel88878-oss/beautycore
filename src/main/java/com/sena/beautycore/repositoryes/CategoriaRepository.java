package com.sena.beautycore.repositoryes;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.beautycore.models.catalogo.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}

