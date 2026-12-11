package com.sena.beautycore.mappers.catalogo;

import com.sena.beautycore.dtos.catalogo.IngresoDto;
import com.sena.beautycore.models.catalogo.Ingreso;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IngresoMapper {

     // De Ingreso a IngresoDto
    @Mapping(source = "id_numero", target = "numero")
    @Mapping(source = "usuario.nom", target = "usuario")
    @Mapping(target = "nombreProducto", ignore = true)
    IngresoDto toDto(Ingreso ingreso);

    // De IngresoDto a Ingreso
    @Mapping(source = "numero", target = "id_numero")
    @Mapping(target = "usuario", ignore = true)
    Ingreso toEntidad(IngresoDto ingresoDto);
}
