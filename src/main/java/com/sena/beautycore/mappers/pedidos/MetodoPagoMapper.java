package com.sena.beautycore.mappers.pedidos;

import org.mapstruct.Mapper;

import com.sena.beautycore.dtos.pedidos.MetodoPagoDto;
import com.sena.beautycore.models.pedidos.MetodoPago;

@Mapper(componentModel = "spring")

public interface MetodoPagoMapper {

    MetodoPago toEntidad(MetodoPagoDto dto);

    MetodoPagoDto toDto(MetodoPago entidad);

}
