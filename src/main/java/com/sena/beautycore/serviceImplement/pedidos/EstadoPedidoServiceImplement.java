package com.sena.beautycore.serviceImplement.pedidos;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.beautycore.dtos.pedidos.EstadoPedidoDto;
import com.sena.beautycore.mappers.pedidos.EstadoPedidoMapper;
import com.sena.beautycore.models.pedidos.EstadoPedido;
import com.sena.beautycore.repositoryes.EstadoPedidoRepository;
import com.sena.beautycore.service.pedidos.EstadoPedidoService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 

public class EstadoPedidoServiceImplement implements EstadoPedidoService {

    private final EstadoPedidoRepository estadoPedidoRepo;
    private final EstadoPedidoMapper estadoPedidoMapper;

    @Override
    @Transactional
    public EstadoPedidoDto crearEstado(EstadoPedidoDto dto) {
        EstadoPedido estado = estadoPedidoMapper.toEntidad(dto);
        return estadoPedidoMapper.toDto(estadoPedidoRepo.save(estado));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EstadoPedidoDto> listarEstados() {
        return estadoPedidoRepo.findAll()
                .stream()
                .map(estadoPedidoMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EstadoPedidoDto obtenerPorId(Byte id) {
        EstadoPedido estado = estadoPedidoRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Estado de pedido no encontrado con ID: " + id));
        return estadoPedidoMapper.toDto(estado);
    }

    @Override
    @Transactional
    public EstadoPedidoDto actualizarEstado(Byte id, EstadoPedidoDto dto) {
        EstadoPedido estado = estadoPedidoRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Estado de pedido no encontrado con ID: " + id));
        estado.setNombreEstado(dto.getNombreEstado());
        return estadoPedidoMapper.toDto(estadoPedidoRepo.save(estado));
    }

    @Override
    @Transactional
    public void eliminarEstado(Byte id) {
        if (!estadoPedidoRepo.existsById(id)) {
            throw new EntityNotFoundException("Estado de pedido no encontrado con ID: " + id);
        }
        estadoPedidoRepo.deleteById(id);
    }

}
