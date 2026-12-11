package com.sena.beautycore.service;

import java.util.List;

import com.sena.beautycore.dtos.ClienteDto;



public interface ClienteService {

    // Registrar un nuevo cliente
    ClienteDto guardar(ClienteDto clienteDto);

    // Listar todos los clientes
    List<ClienteDto> listarTodos();

    // Consultar cliente por ID
    ClienteDto buscarPorId(Long id);

    // Actualizar cliente
    ClienteDto actualizar(Long id, ClienteDto clienteDto);

    // Eliminar cliente
    void eliminar(Long id);

}

