package com.sena.beautycore.dtos;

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

public class DomiciliarioDtoResponse extends UsuarioDtoResponse {


    private String tipVehi;
    private  String placa;
    private String zonaEntre;

    private String nomTipoDoc;

}
