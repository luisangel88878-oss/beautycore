package com.sena.beautycore.dtos.pedidos;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PedidoDto {

    private Integer pedido;
    private String numeroPedido;
    private LocalDate fechaPedido;
    private String estado;
    private BigDecimal total;

}
