package com.sena.beautycore.dtos.pedidos;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter 
@Setter 
@SuperBuilder 
@NoArgsConstructor 
@AllArgsConstructor 

public class PedidoDto {

    // @NotNull (Jakarta Validation): Valida que el campo no llegue nulo en el JSON;
    @NotNull(message = "El cliente es obligatorio")
    private Long idCliente;

    // Opcional al crear el pedido: puede ir null hasta que un administrador asigne al repartidor.
    private Long idDomiciliario;

    @NotNull(message = "El estado del pedido es obligatorio")
    private Byte idEstadoPedido;

    @NotNull(message = "El metodo de pago es obligatorio")
    private Byte idMetodoPago;

    // @Size: Restringe la longitud maxima del texto para que coincida con el VARCHAR(10) de MySQL.
    @Size(max = 10, message = "El numero de pedido no puede superar 10 caracteres")
    private String numeroPedido;

    // Fecha opcional: si el frontend no la envia, el servicio asignara automaticamente la fecha actual (LocalDate.now()).
    private LocalDate fechaPedido;

}
