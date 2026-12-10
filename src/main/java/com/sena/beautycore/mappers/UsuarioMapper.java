package com.sena.beautycore.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.beautycore.dtos.UsuarioDto;
import com.sena.beautycore.dtos.UsuarioDtoResponse;
import com.sena.beautycore.models.Usuario;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    // convertir de Entidad a DTO
    @Mapping(source = "nom", target = "nomb")
    @Mapping(source = "ape", target = "apell")
    @Mapping(source = "dir", target = "direc")
    @Mapping(source = "tel", target = "tele")
    @Mapping(source = "correo", target = "correo")
    @Mapping(source = "tipoDoc.nombre", target = "tipoDoc")
    @Mapping(source = "numDoc", target = "numDoc")
    @Mapping(source = "ciudad.nombre", target = "ciudad")
    @Mapping(source = "ciudad.barrio.nombre", target = "barrio")
    @Mapping(source = "genero.nombre" , target = "genero")
    UsuarioDtoResponse convierteaDto(Usuario usuario);

    // Convertir de DTO a Entidad
    @Mapping(source = "nomb", target = "nom")
    @Mapping(source = "apell", target = "ape")
    @Mapping(source = "direc", target = "dir")
    @Mapping(source = "tele", target = "tel")
    @Mapping(source = "correo", target = "correo")
    @Mapping(source = "numDoc", target = "numDoc")
   
    // Las relaciones se asignan desde el services
    @Mapping(target = "tipoDoc", ignore = true)
    @Mapping(target = "ciudad", ignore = true)
    @Mapping(target = "genero", ignore = true)


    Usuario convierteaEntidad(UsuarioDto usuarioDto);

}
