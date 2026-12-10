package com.sena.beautycore.mappers;

import com.sena.beautycore.dtos.ClienteDto;
import com.sena.beautycore.dtos.ClienteDtoResponse;
import com.sena.beautycore.models.Cliente;

public interface ClienteMappper {

    //De cliente a ClienteDto
    ClienteDtoResponse toDto(Cliente cliente);

    //De clienteDto a Cliente
    Cliente toEntidad(ClienteDto clienteDto);

}
