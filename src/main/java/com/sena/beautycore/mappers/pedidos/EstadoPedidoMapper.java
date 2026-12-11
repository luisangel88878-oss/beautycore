package com.sena.beautycore.mappers.pedidos;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.beautycore.dtos.pedidos.EstadoPedidoDto;
import com.sena.beautycore.models.pedidos.EstadoPedido;

@Mapper(componentModel = "spring")
public interface EstadoPedidoMapper {

    // De EstadoPedido a EstadoPedidoDto
    @Mapping(source = "id_EstaPe", target = "id")
    @Mapping(source = "nombre", target = "nombreEstado")
    EstadoPedidoDto toDto(EstadoPedido estadoPedido);

    // De EstadoPedidoDto a EstadoPedido
    @Mapping(source = "nombreEstado", target = "nombre")
    @Mapping(target = "id_EstaPe", ignore = true)
    EstadoPedido toEntidad(EstadoPedidoDto estadoPedidoDto);
}
