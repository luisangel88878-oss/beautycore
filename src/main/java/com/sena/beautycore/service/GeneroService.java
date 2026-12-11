package com.sena.beautycore.service;

import java.util.List;

import com.sena.beautycore.dtos.GeneroDto;



public interface GeneroService {

    // Listar todos los géneros
    List<GeneroDto> listarGeneros();

    // Consultar género por ID
    GeneroDto buscarPorId(Integer id);

    // Registrar un nuevo género
    GeneroDto crearGenero(GeneroDto generoDto);

    // Actualizar género
    GeneroDto actualizarGenero(Integer id, GeneroDto generoDto);

    // Eliminar género
    void eliminarGenero(Integer id);
}