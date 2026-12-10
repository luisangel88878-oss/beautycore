package com.sena.beautycore.dtos.auth;


import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;


@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDto {

    @NotBlank(message = "El usuario es obligatorio")
    private String user;

    @NotBlank(message = "La contraseña es obligatoria")
    private String pass;
}