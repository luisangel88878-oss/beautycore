package com.sena.beautycore.service.pedidos;

import java.time.LocalDate;
import java.util.List;

import com.sena.beautycore.dtos.pedidos.PedidoDto;
import com.sena.beautycore.dtos.pedidos.PedidoDtoResponse;

public interface PedidoService {

    // CRUD basico
    PedidoDtoResponse crearPedido(PedidoDto pedidoDto);
    List<PedidoDtoResponse> listarPedidos();
    PedidoDtoResponse obtenerPorId(Integer id);
    PedidoDtoResponse actualizarPedido(Integer id, PedidoDto pedidoDto);
    void eliminarPedido(Integer id);

    // Acciones rapidas de gestion
    PedidoDtoResponse asignarDomiciliario(Integer idPedido, Long idDomiciliario);
    PedidoDtoResponse cambiarEstado(Integer idPedido, Byte idEstadoPedido);

    // Consultas personalizadas
    PedidoDtoResponse buscarPorNumeroPedido(String numeroPedido);
    List<PedidoDtoResponse> listarPorCliente(Long idCliente);
    List<PedidoDtoResponse> listarPorDomiciliario(Long idDomiciliario);
    List<PedidoDtoResponse> listarPorEstado(Byte idEstadoPedido);
    List<PedidoDtoResponse> listarPorFecha(LocalDate fecha);
}
