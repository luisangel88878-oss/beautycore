package com.sena.beautycore.service.productos;

import java.util.List;

import com.sena.beautycore.dtos.Productos.CategoriaDto;

public interface CategoriaService {

    CategoriaDto guardar(CategoriaDto categoriaDto);

    List<CategoriaDto> listarcategoria();

    CategoriaDto obtenerPorId(Byte id);

    CategoriaDto actualizarCategoria(Byte id, CategoriaDto categoriaDto);

    // Busca una categoria especifica por su nombre exacto
    CategoriaDto obtenerPorNombre(String nombre);

    // Busca categorias que contengan un texto parcial (para barra de busqueda o
    // filtros)
    List<CategoriaDto> buscarPorNombre(String nombre);

    void eliminarCategoria(Byte id);

}
