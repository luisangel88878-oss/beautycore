package com.sena.beautycore.dtos.pedidos;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor

public class PedidoDtoResponse {

    private Integer idPedido;
    private String numeroPedido;
    private LocalDate fechaPedido;

    // En lugar de devolver todo el objeto Cliente completo (que expondria datos sensibles como la contraseña),
    // "aplanamos" la respuesta enviando unicamente su ID y su nombre completo.
    private Long idCliente;
    private String nombreCliente;

    // Datos resumidos del domiciliario asignado (vendran en null mientras no se asigne un repartidor).
    private Long idDomiciliario;
    private String nombreDomiciliario;

    // Datos resumidos del estado actual del pedido (ej: id = 1, nombreEstado = "Pendiente").
    private Byte idEstadoPedido;
    private String nombreEstado;

    // Datos resumidos del metodo de pago elegido (ej: id = 2, nombreMetodoPago = "Nequi").
    private Byte idMetodoPago;
    private String nombreMetodoPago;

}
