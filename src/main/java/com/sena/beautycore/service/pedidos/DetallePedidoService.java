package com.sena.beautycore.service.pedidos;

import java.math.BigDecimal;
import java.util.List;

import com.sena.beautycore.dtos.pedidos.DetallePedidoDto;


public interface DetallePedidoService {

    // Registrar un nuevo detalle de pedido
    DetallePedidoDto guardar(DetallePedidoDto detallePedidoDto);

    // Listar todos los detalles de pedido
    List<DetallePedidoDto> listarTodos();

    // Consultar detalle de pedido por ID
    DetallePedidoDto buscarPorId(Integer id);

    // Actualizar detalle de pedido
    DetallePedidoDto actualizar(Integer id, DetallePedidoDto detallePedidoDto);

    // Eliminar detalle de pedido
    void eliminar(Integer id);

    // Calcular subtotal de un detalle
    BigDecimal calcularSubtotal(Integer id);

    // Calcular total de todos los detalles
    BigDecimal calcularTotalDetalles();
}
