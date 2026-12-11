package com.sena.beautycore.serviceImplement.pedidos;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.beautycore.dtos.pedidos.PedidoDto;
import com.sena.beautycore.mappers.pedidos.PedidoMapper;
import com.sena.beautycore.models.pedidos.Pedido;
import com.sena.beautycore.repositoryes.PedidoRepository;
import com.sena.beautycore.service.pedidos.PedidoService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;



@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PedidoMapper pedidoMapper;

    // 1. Registrar un nuevo pedido
    @Override
    public PedidoDto guardar(PedidoDto pedidoDto) {

        Pedido pedido = pedidoMapper.toEntity(pedidoDto);

        pedido.setId_pedido(null);

        return pedidoMapper.toDto(
                pedidoRepository.save(pedido));
    }

    // 2. Listar todos los pedidos
    @Override
    public List<PedidoDto> listarTodos() {

        return pedidoRepository.findAll()
                .stream()
                .map(pedidoMapper::toDto)
                .toList();
    }

    // 3. Consultar pedido por ID
    @Override
    public PedidoDto buscarPorId(Integer id) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el pedido con ID: " + id));

        return pedidoMapper.toDto(pedido);
    }

    // 4. Actualizar pedido
    @Override
    public PedidoDto actualizar(Integer id, PedidoDto pedidoDto) {

        Pedido pedidoExistente = pedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el pedido con ID: " + id));

        Pedido pedido = pedidoMapper.toEntity(pedidoDto);

        pedidoExistente.setNumero(pedido.getNumero());
        pedidoExistente.setFecha(pedido.getFecha());
        pedidoExistente.setEstado(pedido.getEstado());
        pedidoExistente.setTotal(pedido.getTotal());

        return pedidoMapper.toDto(
                pedidoRepository.save(pedidoExistente));
    }

    // 5. Eliminar pedido
    @Override
    public void eliminar(Integer id) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el pedido con ID: " + id));

        pedidoRepository.delete(pedido);
    }

    // 6. Calcular total del pedido
    @Override
    public BigDecimal calcularTotal(Integer id, BigDecimal montoCalculado) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el pedido con ID: " + id));

        pedido.setTotal(montoCalculado);

        pedidoRepository.save(pedido);

        return pedido.getTotal();
    }

    // 7. Cambiar estado del pedido
    @Override
    public PedidoDto cambiarEstado(Integer id, String nuevoEstado) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el pedido con ID: " + id));

        pedido.setEstado(nuevoEstado);

        return pedidoMapper.toDto(
                pedidoRepository.save(pedido));
    }
}
