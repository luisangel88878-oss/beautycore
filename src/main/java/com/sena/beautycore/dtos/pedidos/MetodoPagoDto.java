package com.sena.beautycore.dtos.pedidos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data 

public class MetodoPagoDto {

    @NotBlank(message = "El nombre del metodo de pago es obligatorio")
    @Size(max = 30, message = "El nombre no puede superar los 30 caracteres")
    private String nombreMetodoPago;
}
