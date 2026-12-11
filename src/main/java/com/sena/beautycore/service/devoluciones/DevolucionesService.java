package com.sena.beautycore.service.devoluciones;

import java.util.List;

import com.sena.beautycore.dtos.devoluciones.DevolucionesDto;

public interface DevolucionesService {

    // Registrar una nueva devolución
    DevolucionesDto crear(DevolucionesDto dto);

    // Listar todas las devoluciones
    List<DevolucionesDto> listarTodas();

    // Consultar devolución por ID
    DevolucionesDto buscarPorId(Integer id);

    // Actualizar devolución
    DevolucionesDto actualizar(Integer id, DevolucionesDto dto);

    // Eliminar devolución
    void eliminar(Integer id);

    // Validar motivo de devolución
    boolean validarMotivo(Integer devolucionesId);

    // Autorizar reembolso
    DevolucionesDto autorizarReembolso(Integer devolucionesId);

}
