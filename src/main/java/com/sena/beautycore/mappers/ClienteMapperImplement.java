package com.sena.beautycore.mappers;

import org.springframework.stereotype.Component;

import com.sena.beautycore.dtos.ClienteDto;
import com.sena.beautycore.dtos.ClienteDtoResponse;
import com.sena.beautycore.models.Cliente;

@Component
public class ClienteMapperImplement implements ClienteMappper {

    @Override
    public ClienteDtoResponse toDto(Cliente cliente) {

        // Valida que tenga datos

        if (cliente == null) {
            return null;
        }

        // convertir de cliente a clienteDTO
        return ClienteDtoResponse.builder()
                // Atributos del cliente
                .id(cliente.getId())
                .nomb(cliente.getNom())
                .apell(cliente.getApe())
                .direc(cliente.getDir())
                .tele(cliente.getTel())
                // Nombre del tipo de documento
                .tipoDoc(cliente.getTipoDoc().getNombre())
                .numDoc(cliente.getNumDoc())
                // Ubicación
                .ciudad(cliente.getCiudad().getNombre())
                .barrio(
                        cliente.getCiudad()
                                .getBarrio()
                                .getNombre())
                // Atributos de clienteDtoResponse
                .tipCli(cliente.getTipoCliente().getNom_TipoCli())
                .pts(cliente.getPuntos())
                .build();
    }

    @Override
    public Cliente toEntidad(ClienteDto clienteDto) {

        // Atributos de usuarioDto
        return Cliente.builder()
                .id(clienteDto.getId())
                .nom(clienteDto.getNomb())
                .ape(clienteDto.getApell())
                .tel(clienteDto.getTele())
                .dir(clienteDto.getDirec())
                .numDoc(clienteDto.getNumDoc())
                // atributos de ClienteDto
                .tipoCliente(null) // Se establece como null, ya que se asignará posteriormente en el servicio
                .tipoDoc(null) // Se establece como null, ya que se asignará posteriormente en el servicio
                .ciudad(null)

                // No es necesario mapear tipo de cliente porque
                // tiene relacion con la entidad TiposCliente
                .puntos(0) // Inicializa los puntos en 0 al crear un nuevo cliente
                .build();
    }
}
