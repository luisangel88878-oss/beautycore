package com.sena.beautycore.dtos.pedidos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data 

public class EstadoPedidoDto {

    @NotBlank(message = "El nombre del estado es obligatorio")
@Size(max = 30, message = "El nombre del estado no puede superar los 30 caracteres")
private String nombreEstado;

}
