package com.sena.beautycore.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class DomiciliarioDto extends UsuarioDto {

    private Long domiciliario;

    @NotBlank(message = "La zona de entrega es obligatoria")
    @Size(max = 100, message = "La zona de entrega no puede superar los 100 caracteres")
    private String zonaEntrega;

}
