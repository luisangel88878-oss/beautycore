package com.sena.beautycore.mappers.devoluciones;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.beautycore.dtos.devoluciones.MetodoReembolsoDto;
import com.sena.beautycore.models.devoluciones.MetodoReembolso;

@Mapper(componentModel = "spring")
public interface MetodoReembolsoMapper {

    @Mapping(source = "idMetReem", target = "idMetodoReembolso")
    @Mapping(source = "nomb", target = "nombre")
    @Mapping(source = "desc", target = "descripcion")
    @Mapping(source = "act", target = "activo")
    MetodoReembolsoDto toDto(MetodoReembolso entity);

    @Mapping(target = "idMetReem", ignore = true)
    @Mapping(source = "nombre", target = "nomb")
    @Mapping(source = "descripcion", target = "desc")
    @Mapping(source = "activo", target = "act")
    MetodoReembolso toEntidad(MetodoReembolsoDto dto);
}
