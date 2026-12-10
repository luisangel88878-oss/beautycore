package com.sena.beautycore.dtos;
import java.time.LocalDate;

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
public class AdministradorDto extends UsuarioDto { 

    private LocalDate fechaIngreso;

    private Boolean activo;
}
