package com.sena.beautycore.service.pedidos;

import java.util.List;

import com.sena.beautycore.dtos.pedidos.EstadoPedidoDto;

public interface EstadoPedidoService {

    EstadoPedidoDto crearEstado(EstadoPedidoDto dto);
    List<EstadoPedidoDto> listarEstados();
    EstadoPedidoDto obtenerPorId(Byte id);
    EstadoPedidoDto actualizarEstado(Byte id, EstadoPedidoDto dto);
    void eliminarEstado(Byte id);

}
