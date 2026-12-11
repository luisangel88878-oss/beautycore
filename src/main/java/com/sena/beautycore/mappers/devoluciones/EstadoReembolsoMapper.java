package com.sena.beautycore.mappers.devoluciones;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.beautycore.dtos.devoluciones.EstadoReembolsoDto;
import com.sena.beautycore.models.devoluciones.EstadoReembolso;


@Mapper(componentModel = "spring")
public interface EstadoReembolsoMapper {

    EstadoReembolsoDto toDto(EstadoReembolso entity);

    @Mapping(target = "idEstadoReembolso", ignore = true)
    EstadoReembolso toEntidad(EstadoReembolsoDto dto);
}

