package com.sena.beautycore.mappers;

import org.springframework.stereotype.Component;

import com.sena.beautycore.dtos.DomiciliarioDto;
import com.sena.beautycore.dtos.DomiciliarioDtoResponse;
import com.sena.beautycore.models.Domiciliario;

@Component
public class DomiciliarioMapperImplement implements DomiciliarioMapper {

    @Override
    public DomiciliarioDtoResponse toDto(Domiciliario domiciliario) {

        // Valida que tenga datos
        if (domiciliario == null) {
            return null;
        }

        // Convertir de domiciliario a domiciliarioDTO

        return DomiciliarioDtoResponse.builder()
                // Atributos del domiciliario
                .id(domiciliario.getId())
                .nomb(domiciliario.getNom())
                .apell(domiciliario.getApe())
                .direc(domiciliario.getDir())
                .tele(domiciliario.getTel())
                // Nombre del tipo de documento
                .tipoDoc(domiciliario.getTipoDoc().getNombre())
                .numDoc(domiciliario.getNumDoc())
                // Ubicación
                .ciudad(domiciliario.getCiudad().getNombre())
                .barrio(
                        domiciliario.getCiudad()
                                .getBarrio()
                                .getNombre())
                // Atributos de domiciliarioDtoResponse
                .tipVehi(domiciliario.getTipoVehiculo())
                .build();

    }

    @Override
    public Domiciliario toEntidad(DomiciliarioDto domiciliarioDto) {

        if (domiciliarioDto == null) {
            return null;
        }

        // Atributos de UsuarioDto
        return Domiciliario.builder()
                .id(domiciliarioDto.getId())
                .nom(domiciliarioDto.getNomb())
                .ape(domiciliarioDto.getApell())
                .tel(domiciliarioDto.getTele())
                .dir(domiciliarioDto.getDirec())
                .numDoc(domiciliarioDto.getNumDoc())
                // atributos de DomiciliarioDto
                .tipoDoc(null) // Se establece como null, ya que se asignará posteriormente en el servicio
                .ciudad(null) // Se establece como null, ya que se asignará posteriormente en el servicio
                .tipoVehiculo(domiciliarioDto.getTipoVehi())
                .build();
    }
}