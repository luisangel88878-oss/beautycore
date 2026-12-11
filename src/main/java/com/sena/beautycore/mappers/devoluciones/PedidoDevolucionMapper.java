package com.sena.beautycore.mappers.devoluciones;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.beautycore.dtos.devoluciones.PedidoDevolucionDtoo;
import com.sena.beautycore.models.devoluciones.PedidoDevolucion;


@Mapper(componentModel = "spring")
public interface PedidoDevolucionMapper {

    PedidoDevolucionDtoo toDto(PedidoDevolucion entity);

    @Mapping(target = "idPedidoDevolucion", ignore = true)
    PedidoDevolucion toEntity(PedidoDevolucionDtoo dto);
}
