package com.sena.beautycore.dtos.Productos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
@SuperBuilder 

public class ProductoDtoResponse {

    // Identificador unico del producto (tipo Byte)
    private Byte idProducto;

    // ID de la categoria asociada (tipo Byte)
    private Byte tipoCategoria;

    // Nombre legible de la categoria asociada (ej: "Perfumeria Femenina")
    private String nombCategoria;

    // Nombre comercial del perfume
    private String nombreProducto;

    // Precio unitario del perfume
    private Float precioProducto;

    // Estado actual del producto
    private String estadoProducto;

    // Unidades disponibles en inventario
    private Integer stock;

}
