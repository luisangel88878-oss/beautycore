package com.sena.beautycore.mappers.productos;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.beautycore.dtos.Productos.ProductoDto;
import com.sena.beautycore.dtos.Productos.ProductoDtoResponse;
import com.sena.beautycore.models.catalogo.Producto;

@Mapper (componentModel = "spring")

public interface ProductoMapper {

    // Convierte el DTO de entrada a entidad Producto
    // Se ignoran idProducto (es autogenerado) y categoria (se busca y asigna en el
    // servicio)
    @Mapping (target = "idProducto", ignore = true)
    @Mapping (target = "categoria", ignore = true)
    Producto toEntidad(ProductoDto productoDto);

    // Convierte la entidad Producto a ProductoResponseDto para enviar la respuesta
    // al cliente
    // Extrae el ID y el nombre de la categoria asociada hacia los campos planos del
    // DTO
    @Mapping(source = "categoria.idCategoria", target = "tipoCategoria")
    @Mapping(source = "categoria.nombCategoria", target = "nombCategoria")
    ProductoDtoResponse toDto(Producto producto);

}
