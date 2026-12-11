package com.sena.beautycore.mappers.auth;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.beautycore.dtos.auth.UsuarioAuthResponseDto;
import com.sena.beautycore.models.auth.UsuarioAuth;
import com.sena.beautycore.models.auth.UsuarioAuthRol;


@Mapper(componentModel = "spring")
public interface UsuarioAuthMapper {

    @Mapping(source = "usuario.id", target = "usuarioId")
    @Mapping(source = "usuario.corr", target = "correoUsuario")
    @Mapping(target = "roles", expression = "java(mapRoles(entity.getRoles()))")
    UsuarioAuthResponseDto toResponseDto(UsuarioAuth entity);

    default Set<String> mapRoles(Set<UsuarioAuthRol> roles) {
        if (roles == null || roles.isEmpty()) {
            return Collections.emptySet();
        }
        return roles.stream()
                .filter(uar -> uar != null
                        && uar.isActivo()
                        && uar.getRol() != null
                        && uar.getRol().getNombre() != null)
                .map(uar -> uar.getRol().getNombre())
                .collect(Collectors.toSet());
    }
}
