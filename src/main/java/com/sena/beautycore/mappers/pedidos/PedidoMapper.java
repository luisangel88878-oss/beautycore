package com.sena.beautycore.mappers.pedidos;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.beautycore.dtos.pedidos.PedidoDto;

import com.sena.beautycore.models.pedidos.Pedido;

@Mapper(componentModel = "spring")
public interface PedidoMapper {

    // De Pedido a PedidoDto
    @Mapping(source = "id_pedido", target = "pedido")
    @Mapping(source = "numero", target = "numeroPedido")
    @Mapping(source = "fecha", target = "fechaPedido")
    PedidoDto toDto(Pedido entity);

    // De PedidoDto a Pedido
    @Mapping(target = "id_pedido", ignore = true)
    @Mapping(source = "numeroPedido", target = "numero")
    @Mapping(source = "fechaPedido", target = "fecha")
    Pedido toEntity(PedidoDto dto);
}
