package com.sena.beautycore.service;

import java.util.List;

import com.sena.beautycore.dtos.DomiciliarioDto;
import com.sena.beautycore.dtos.DomiciliarioDtoResponse;
public interface DomiciliariosService {

    // Registrar un nuevo domiciliario
    DomiciliarioDtoResponse guardar(DomiciliarioDto domiciliarioDto);

    // Listar todos los domiciliarios
    List<DomiciliarioDtoResponse> listarTodos();

    // Consultar domiciliario por ID
    DomiciliarioDtoResponse buscarPorId(Long id);

    // Actualizar domiciliario
    DomiciliarioDtoResponse actualizar(Long id, DomiciliarioDto domiciliarioDto);

    // Eliminar domiciliario
    void eliminar(Long id);

}
