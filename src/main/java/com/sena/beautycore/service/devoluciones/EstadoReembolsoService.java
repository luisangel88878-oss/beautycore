package com.sena.beautycore.service.devoluciones;

import java.util.List;

import com.sena.beautycore.dtos.devoluciones.EstadoReembolsoDto;

public interface EstadoReembolsoService {


    List<EstadoReembolsoDto> listarTodos();

    EstadoReembolsoDto buscarPorId(Integer id);

    EstadoReembolsoDto guardar(EstadoReembolsoDto dto);

    EstadoReembolsoDto actualizar(Integer id, EstadoReembolsoDto dto);
    
    void eliminar(Integer id);
}
