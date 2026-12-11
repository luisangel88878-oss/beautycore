package com.sena.beautycore.mappers.devoluciones;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.beautycore.dtos.devoluciones.DevolucionesDto;
import com.sena.beautycore.models.devoluciones.Devoluciones;

@Mapper(componentModel = "spring")
public interface DevolucionesMapper {

    DevolucionesDto toDto(Devoluciones entity);

    @Mapping(target = "id_devolu", ignore = true)
    Devoluciones toEntidad(DevolucionesDto dto);
}
