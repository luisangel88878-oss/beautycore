package com.sena.beautycore.mappers.productos;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.beautycore.dtos.Productos.CategoriaDto;
import com.sena.beautycore.models.catalogo.Categoria;

@Mapper (componentModel = "spring")

public interface CategoriaMapper {


    // Convierte la entidad Categoria a CategoriaDto para devolverlo en los
    // endpoints
    CategoriaDto toDto(Categoria categoria);
    
    // Convierte el DTO de entrada a entidad ignorando el ID autogenerado

    @Mapping (target = "idCategoria", ignore = true)
    Categoria toEntidad(CategoriaDto categoriaDto);


}
