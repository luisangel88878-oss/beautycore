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
public class UsuarioDtoResponse {

    private Long id;

    private String nomb;

    private String apell;

    private String direc;

    private String tele;

    private String correo;

    private String password;

    private String genero;

    // Nombre del tipo de documento
    private String tipoDoc;

    private String numDoc;

    // Ubicación
    private String ciudad;

    private String barrio;

}