package com.sena.beautycore.dtos.pedidos;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DetallePedidoDto {

    private Integer idDetallePedido;
    private Integer cantidad;
    private Float precioVenta;
    private BigDecimal subtotal;

    private Integer idPedido;
    private Integer idProducto;

}