package com.sena.beautycore.service;

import java.util.List;

import com.sena.beautycore.dtos.ClienteDto;
import com.sena.beautycore.dtos.ClienteDtoResponse;

public interface ClienteService {

    ClienteDtoResponse guardar(ClienteDto clienteDto);

    List<ClienteDtoResponse> listarTodos();

    ClienteDtoResponse buscaCliId(Long id);

    ClienteDtoResponse actualizar(Long id, ClienteDto clienteDto);

    ClienteDtoResponse buscarPorDocumento(Byte tipoDocId, String numDoc);

    void eliminar(Long id);


}
