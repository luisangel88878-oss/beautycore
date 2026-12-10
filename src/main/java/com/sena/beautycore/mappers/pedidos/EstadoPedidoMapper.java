package com.sena.beautycore.mappers.pedidos;

import org.mapstruct.Mapper;

import com.sena.beautycore.dtos.pedidos.EstadoPedidoDto;
import com.sena.beautycore.models.pedidos.EstadoPedido;

@Mapper(componentModel = "spring")

public interface EstadoPedidoMapper {

  // Debe devolver EstadoPedido (la Entidad), NO EstadoPedidoDto
    EstadoPedido toEntidad(EstadoPedidoDto dto);

    // Debe devolver EstadoPedidoDto
    EstadoPedidoDto toDto(EstadoPedido entidad);
}
