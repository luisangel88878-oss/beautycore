package com.sena.beautycore.serviceImplement.pedidos;


import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.beautycore.dtos.devoluciones.PedidoDevolucionDtoo;
import com.sena.beautycore.mappers.devoluciones.PedidoDevolucionMapper;
import com.sena.beautycore.models.devoluciones.PedidoDevolucion;
import com.sena.beautycore.repositoryes.PedidoDevolucionRepository;
import com.sena.beautycore.service.devoluciones.PedidoDevolucionService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class PedidoDevolucionServiceImpl implements PedidoDevolucionService {

    private final PedidoDevolucionRepository pedidoDevolucionRepository;
    private final PedidoDevolucionMapper pedidoDevolucionMapper;

    // 1. Registrar una nueva devolución
    @Override
    public PedidoDevolucionDtoo guardar(PedidoDevolucionDtoo pedidoDevolucionDto) {

        PedidoDevolucion pedidoDevolucion = pedidoDevolucionMapper.toEntity(pedidoDevolucionDto);

        pedidoDevolucion.setIdPedidoDevolucion(null);

        return pedidoDevolucionMapper.toDto(
                pedidoDevolucionRepository.save(pedidoDevolucion));
    }

    // 2. Listar todas las devoluciones
    @Override
    public List<PedidoDevolucionDtoo> listarTodos() {

        return pedidoDevolucionRepository.findAll()
                .stream()
                .map(pedidoDevolucionMapper::toDto)
                .toList();
    }

    // 3. Consultar devolución por ID
    @Override
    public PedidoDevolucionDtoo buscarPorId(Integer id) {

        PedidoDevolucion pedidoDevolucion = pedidoDevolucionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la devolución con ID: " + id));

        return pedidoDevolucionMapper.toDto(pedidoDevolucion);
    }

    // 4. Actualizar devolución
    @Override
    public PedidoDevolucionDtoo actualizar(Integer id, PedidoDevolucionDtoo pedidoDevolucionDto) {

        PedidoDevolucion pedidoDevolucionExistente = pedidoDevolucionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la devolución con ID: " + id));

        PedidoDevolucion pedidoDevolucion = pedidoDevolucionMapper.toEntity(pedidoDevolucionDto);

        pedidoDevolucionExistente.setMotivoDevolucion(
                pedidoDevolucion.getMotivoDevolucion());

        return pedidoDevolucionMapper.toDto(
                pedidoDevolucionRepository.save(pedidoDevolucionExistente));
    }

    // 5. Eliminar devolución
    @Override
    public void eliminar(Integer id) {

        PedidoDevolucion pedidoDevolucion = pedidoDevolucionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la devolución con ID: " + id));

        pedidoDevolucionRepository.delete(pedidoDevolucion);
    }

    // 6. Procesar devolución
    @Override
    public PedidoDevolucionDtoo procesarDevolucion(Integer id) {

        PedidoDevolucion pedidoDevolucion = pedidoDevolucionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la devolución con ID: " + id));

        return pedidoDevolucionMapper.toDto(
                pedidoDevolucionRepository.save(pedidoDevolucion));
    }
}

