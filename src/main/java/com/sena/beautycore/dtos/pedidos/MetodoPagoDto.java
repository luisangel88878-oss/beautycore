package com.sena.beautycore.dtos.pedidos;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class MetodoPagoDto {

    private Long id;
    private String nombreMetodoPago;
}
