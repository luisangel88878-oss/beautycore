package com.sena.beautycore.mappers.pedidos;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.beautycore.dtos.pedidos.PedidoDto;
import com.sena.beautycore.dtos.pedidos.PedidoDtoResponse;
import com.sena.beautycore.models.pedidos.Pedido;

@Mapper(componentModel = "spring")

public interface PedidoMapper {

    // Convierte el JSON de entrada (DTO) a Entidad.
    // ignore = true: Ignoramos el ID (es autoincremental) y las relaciones porque las buscamos en BD dentro del Service.
    @Mapping(target = "idPedido", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "domiciliario", ignore = true)
    @Mapping(target = "estadoPedido", ignore = true)
    @Mapping(target = "metodoPago", ignore = true)
    Pedido toEntidad(PedidoDto pedidoDto);

    // Convierte la Entidad a respuesta JSON (ResponseDto).
    // source -> target: Saca solo el ID y el nombre de cada relacion para no devolver objetos gigantes ni datos sensibles.
    @Mapping(source = "cliente.id", target = "idCliente")
    // expression: Ejecuta Java directo para unir nombre y apellido del cliente sin que de error si es null
    @Mapping(target = "nombreCliente", expression = "java(pedido.getCliente() != null ? pedido.getCliente().getNom() + \" \" + pedido.getCliente().getApe() : null)")
    @Mapping(source = "domiciliario.id", target = "idDomiciliario")
    @Mapping(target = "nombreDomiciliario", expression = "java(pedido.getDomiciliario() != null ? pedido.getDomiciliario().getNom() + \" \" + pedido.getDomiciliario().getApe() : null)")
    @Mapping(source = "estadoPedido.idEstadoPedido", target = "idEstadoPedido")
    @Mapping(source = "estadoPedido.nombreEstado", target = "nombreEstado")
    @Mapping(source = "metodoPago.idMetodoPago", target = "idMetodoPago")
    @Mapping(source = "metodoPago.nombreMetodoPago", target = "nombreMetodoPago")
    PedidoDtoResponse toResponseDto(Pedido pedido);

}
