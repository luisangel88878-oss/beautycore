package com.sena.beautycore.service.devoluciones;

import java.util.List;

import com.sena.beautycore.dtos.devoluciones.PedidoDevolucionDtoo;


public interface PedidoDevolucionService {

    // Registrar una nueva devolución
    PedidoDevolucionDtoo guardar(PedidoDevolucionDtoo pedidoDevolucionDto);

    // Listar todas las devoluciones
    List<PedidoDevolucionDtoo> listarTodos();

    // Consultar devolución por ID
    PedidoDevolucionDtoo buscarPorId(Integer id);

    // Actualizar devolución
    PedidoDevolucionDtoo actualizar(Integer id, PedidoDevolucionDtoo pedidoDevolucionDto);

    // Eliminar devolución
    void eliminar(Integer id);

    // Procesar devolución
    PedidoDevolucionDtoo procesarDevolucion(Integer id);
}

