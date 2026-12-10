package com.sena.beautycore.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder

public class DomiciliarioDto extends UsuarioDto{

    private String tipoVehi;
    private String placa;
    private String zonaEntre;
}
