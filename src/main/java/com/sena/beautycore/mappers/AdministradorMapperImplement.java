package com.sena.beautycore.mappers;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import com.sena.beautycore.dtos.AdministradorDto;
import com.sena.beautycore.dtos.AdministradorDtoResponse;
import com.sena.beautycore.models.Administrador;

@Component
public class AdministradorMapperImplement implements AdministradorMapper {

    @Override
    public AdministradorDtoResponse toDto(Administrador administrador) {

        // Valida que el objeto no venga nulo
        if (administrador == null) {
            return null;
        }

        // Convertir de Entidad Administrador a AdministradorDtoResponse
        return AdministradorDtoResponse.builder()
                // Atributos heredados de Usuario
                .id(administrador.getId())
                .nomb(administrador.getNom())
                .apell(administrador.getApe())
                .direc(administrador.getDir())
                .tele(administrador.getTel())
                .correo(administrador.getCorreo())
                // Nombre del tipo de documento
                .tipoDoc(administrador.getTipoDoc().getNombre())
                .numDoc(administrador.getNumDoc())
                // Ubicación
                .ciudad(administrador.getCiudad().getNombre())
                .barrio(
                        administrador.getCiudad()
                                .getBarrio()
                                .getNombre())
                // Atributo propio de Administrador
                .fechaIngreso(administrador.getFechaIngreso())
                .build();
    }

    @Override
    public Administrador toEntidad(AdministradorDto administradorDto) {

        if (administradorDto == null) {
            return null;
        }

        // Convertir de AdministradorDto a Entidad Administrador
        return Administrador.builder()
                .id(administradorDto.getId())
                .nom(administradorDto.getNomb())
                .ape(administradorDto.getApell())
                .tel(administradorDto.getTele())
                .dir(administradorDto.getDirec())
                .correo(administradorDto.getCorreo())
                .numDoc(administradorDto.getNumDoc())
                // Las relaciones se dejan en null para asignarlas en el Service
                .tipoDoc(null)
                .ciudad(null)
                // Si no envían fechaIngreso en el JSON, toma la fecha actual por defecto
                .fechaIngreso(
                        administradorDto.getFechaIngreso() != null
                                ? administradorDto.getFechaIngreso()
                                : LocalDate.now())
                .build();
    }
}


