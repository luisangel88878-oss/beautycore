package com.sena.beautycore.mappers;

import com.sena.beautycore.dtos.DomiciliarioDto;
import com.sena.beautycore.dtos.DomiciliarioDtoResponse;
import com.sena.beautycore.models.Domiciliario;

public interface DomiciliarioMapper {

    DomiciliarioDtoResponse toDto(Domiciliario domiciliario);

    Domiciliario toEntidad(DomiciliarioDto domiciliarioDto);

}
