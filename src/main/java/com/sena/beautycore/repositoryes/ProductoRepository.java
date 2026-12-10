package com.sena.beautycore.repositoryes;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.beautycore.models.catalogo.Producto;

public interface ProductoRepository extends JpaRepository <Producto, Byte> {

    /**
     * Obtiene todos los productos que pertenecen a una categoría específica según
     * su ID
     */

    /* Verifica si ya existe un producto registrado con ese mismo nombre */ 
    boolean existsByNombProducto(String nombProducto);

    // Filtra todos los productos pertenecientes a una categoria segun su ID (tipo
    // Byte)
    List<Producto> findByCategoriaIdCategoria(Byte idCategoria);

    // Filtra los productos según su estado (ej: "Disponible", "Agotado")
    List<Producto> findByEstadoProducto(String estadoProducto);

    // Filtra perfumes que tengan stock mayor a un numero dado (ej: stock > 0)
    List<Producto> findByStockGreaterThan(Integer stock);

    // Filtra perfumes cuyo precio este dentro de un rango minimo y maximo
    List<Producto> findByPrecioProductoBetween(Float precioMin, Float precioMax);
    
}


