package com.sena.beautycore.mappers.pedidos;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.beautycore.dtos.pedidos.DetallePedidoDto;
import com.sena.beautycore.models.pedidos.DetallePedido;

import java.math.BigDecimal;

@Mapper(componentModel = "spring")
public interface DetallePedidoMapper {

    @Mapping(target = "subtotal", expression = "java(calcularSubtotal(entity))")
    DetallePedidoDto toDto(DetallePedido entity);

    DetallePedido toEntidad(DetallePedidoDto dto);

    default BigDecimal calcularSubtotal(DetallePedido entity) {
        if (entity == null || entity.getCantidad() == null || entity.getPrecioVenta() == null) {
            return BigDecimal.ZERO;
        }
        return BigDecimal.valueOf(entity.getPrecioVenta().doubleValue())
                .multiply(BigDecimal.valueOf(entity.getCantidad()));
    }
}
