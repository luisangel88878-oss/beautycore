package com.sena.beautycore.service.devoluciones;

import java.util.List;

import com.sena.beautycore.dtos.devoluciones.MetodoReembolsoDto;

public interface MetodoReembolsoService {

    List<MetodoReembolsoDto> listarTodos();

    List<MetodoReembolsoDto> listarActivos();

    MetodoReembolsoDto buscarPorId(Integer id);

    MetodoReembolsoDto guardar(MetodoReembolsoDto dto);

    MetodoReembolsoDto actualizar(Integer id, MetodoReembolsoDto dto);
    
    void eliminar(Integer id);
}