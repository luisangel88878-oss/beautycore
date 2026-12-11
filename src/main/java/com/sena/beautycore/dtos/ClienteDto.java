package com.sena.beautycore.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder

public class ClienteDto extends UsuarioDto {

    private Integer tipoClienteId;
    private String tipoClienteNombre;

    @NotBlank(message = "El barrio es obligatorio")
    @Size(min = 2, max = 100, message = "El barrio debe tener entre 2 y 100 caracteres")
    private String barrio;
}
