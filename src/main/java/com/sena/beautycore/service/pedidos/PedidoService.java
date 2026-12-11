package com.sena.beautycore.service.pedidos;

import java.math.BigDecimal;
import java.util.List;

import com.sena.beautycore.dtos.pedidos.PedidoDto;

public interface PedidoService {

    // Registrar un nuevo pedido
    PedidoDto guardar(PedidoDto pedidoDto);

    // Listar todos los pedidos
    List<PedidoDto> listarTodos();

    // Consultar pedido por ID
    PedidoDto buscarPorId(Integer id);

    // Actualizar pedido
    PedidoDto actualizar(Integer id, PedidoDto pedidoDto);

    // Eliminar pedido
    void eliminar(Integer id);

    // Calcular total del pedido
    BigDecimal calcularTotal(Integer id, BigDecimal montoCalculado);

    // Cambiar estado del pedido
    PedidoDto cambiarEstado(Integer id, String nuevoEstado);
}