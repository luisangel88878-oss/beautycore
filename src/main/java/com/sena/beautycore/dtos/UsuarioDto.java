package com.sena.beautycore.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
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
public class UsuarioDto {

    private Long id;

    @NotBlank(message = "El numero de identificacion es obligatorio")
    @Size(min = 10, max = 10,
        message = "El numero de identificacion debe tener 10 caracteres")
    private String numIden;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 60,
        message = "El nombre debe tener entre 3 y 60 caracteres")
    private String nomb;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(min = 3, max = 60,
        message = "El apellido debe tener entre 3 y 60 caracteres")
    private String apell;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo debe ser valido")
    @Size(min = 3, max = 60,
        message = "El correo debe tener entre 3 y 60 caracteres")
    private String corre;

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 6, max = 255,
        message = "La contraseña debe tener entre 6 y 255 caracteres")
    private String contraseña;

    @NotBlank(message = "La direccion es obligatoria")
    @Size(min = 3, max = 20,
        message = "El apellido o direccion debe tener entre 3 y 20 caracteres")
    private String direc;

    @Size(max = 60, message = "El barrio debe tener maximo 60 caracteres")
    private String barrio;

    @Size(max = 60, message = "La localidad debe tener maximo 60 caracteres")
    private String localidad;

    @NotBlank(message = "La fecha de nacimiento es obligatoria")
    @Size(min = 10, max = 10,
        message = "La fecha de nacimiento debe tener 10 caracteres")
    private String fechaNaci;

    @NotBlank(message = "El telefono es obligatorio")
    @Size(min = 10, max = 10,
        message = "El telefono debe tener 10 caracteres")
    private String tele;

}