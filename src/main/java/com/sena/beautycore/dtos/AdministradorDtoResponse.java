package com.sena.beautycore.dtos;

import java.time.LocalDate;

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

public class AdministradorDtoResponse extends UsuarioDtoResponse{

    private LocalDate fechaIngreso; 

}
