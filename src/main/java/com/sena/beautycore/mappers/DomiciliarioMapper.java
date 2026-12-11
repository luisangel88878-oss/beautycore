package com.sena.beautycore.mappers;

import com.sena.beautycore.dtos.DomiciliarioDto;
import com.sena.beautycore.dtos.DomiciliarioDtoResponse;
import com.sena.beautycore.models.Domiciliario;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DomiciliarioMapper {

    // De Domiciliario a DomiciliarioDtoResponse
    @Mapping(source = "id", target = "domiciliario")
    @Mapping(source = "nom", target = "nombre")
    @Mapping(source = "zonaEntrega", target = "zonaEntrega")
    @Mapping(source = "tel", target = "telefono")
    DomiciliarioDtoResponse toDto(Domiciliario domiciliario);

    // De DomiciliarioDto a Domiciliario
    @Mapping(source = "domiciliario", target = "id")
    @Mapping(source = "zonaEntrega", target = "zonaEntrega")
    Domiciliario toEntidad(DomiciliarioDto domiciliarioDto);
}

