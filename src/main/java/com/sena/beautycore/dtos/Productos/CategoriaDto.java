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

public class CategoriaDto {

    // Identificador de la categoría (se ignora al crear, se devuelve al consultar)
    private Byte idCategoria;

    // Nombre de la categoría a registrar o actualizar
    private String nombreCategoria;





}
