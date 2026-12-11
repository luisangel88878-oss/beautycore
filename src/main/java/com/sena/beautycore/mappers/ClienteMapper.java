package com.sena.beautycore.mappers;

import com.sena.beautycore.dtos.ClienteDto;
import com.sena.beautycore.models.Cliente;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = UsuarioMapper.class)
public interface ClienteMapper {

    // De Cliente a ClienteDto
    @Mapping(source = "numIde", target = "numIden")
    @Mapping(source = "nom", target = "nomb")
    @Mapping(source = "ape", target = "apell")
    @Mapping(source = "corr", target = "corre")
    @Mapping(source = "dir", target = "direc")
    @Mapping(source = "fechaNac", target = "fechaNaci")
    @Mapping(source = "tel", target = "tele")
    @Mapping(source = "tipoCliente", target = "tipoClienteId")
    ClienteDto toDto(Cliente cliente);

    // De ClienteDto a Cliente
    @Mapping(source = "numIden", target = "numIde")
    @Mapping(source = "nomb", target = "nom")
    @Mapping(source = "apell", target = "ape")
    @Mapping(source = "corre", target = "corr")
    @Mapping(source = "direc", target = "dir")
    @Mapping(source = "fechaNaci", target = "fechaNac")
    @Mapping(source = "tele", target = "tel")
    @Mapping(source = "tipoClienteId", target = "tipoCliente")
    @Mapping(target = "id", ignore = true)
    Cliente toEntidad(ClienteDto clienteDto);
}
