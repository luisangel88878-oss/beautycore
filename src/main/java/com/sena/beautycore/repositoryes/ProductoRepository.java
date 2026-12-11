package com.sena.beautycore.repositoryes;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.beautycore.models.catalogo.Producto;

public interface ProductoRepository extends JpaRepository <Producto, Integer> {

}


