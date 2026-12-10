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

public class ProductoDto {

    private Byte idProducto;

    private Byte tipoCategoria;

    private String nombProducto;

    private String estadoProducto;

    private Integer stock;

    private Float precioProducto;

}
