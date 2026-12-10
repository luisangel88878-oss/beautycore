package com.sena.beautycore.mappers;

import com.sena.beautycore.dtos.AdministradorDto;
import com.sena.beautycore.dtos.AdministradorDtoResponse;
import com.sena.beautycore.models.Administrador;

public interface AdministradorMapper {

    AdministradorDtoResponse toDto(Administrador administrador);

    Administrador toEntidad(AdministradorDto administradorDto);

}
