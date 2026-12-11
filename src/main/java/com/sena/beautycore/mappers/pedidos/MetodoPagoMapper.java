package com.sena.beautycore.mappers.pedidos;

import org.mapstruct.Mapper;

import com.sena.beautycore.dtos.pedidos.MetodoPagoDto;
import com.sena.beautycore.models.pedidos.MetodoPago;

import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MetodoPagoMapper {

    // De MetodoPago a MetodoPagoDto
    @Mapping(source = "id_Metodo_Pago", target = "id")
    MetodoPagoDto toDto(MetodoPago metodoPago);

    // De MetodoPagoDto a MetodoPago
    @Mapping(source = "id", target = "id_Metodo_Pago")
    MetodoPago toEntidad(MetodoPagoDto metodoPagoDto);
}
