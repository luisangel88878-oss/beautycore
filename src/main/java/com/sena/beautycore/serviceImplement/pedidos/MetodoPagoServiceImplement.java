package com.sena.beautycore.serviceImplement.pedidos;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.beautycore.dtos.pedidos.MetodoPagoDto;
import com.sena.beautycore.mappers.pedidos.MetodoPagoMapper;
import com.sena.beautycore.models.pedidos.MetodoPago;
import com.sena.beautycore.repositoryes.MetodoPagoRepository;
import com.sena.beautycore.service.pedidos.MetodoPagoService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 

public class MetodoPagoServiceImplement implements MetodoPagoService {

    private final MetodoPagoRepository metodoPagoRepo;
    private final MetodoPagoMapper metodoPagoMapper;

    @Override
    @Transactional
    public MetodoPagoDto crearMetodoPago(MetodoPagoDto dto) {
        MetodoPago metodo = metodoPagoMapper.toEntidad(dto);
        return metodoPagoMapper.toDto(metodoPagoRepo.save(metodo));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MetodoPagoDto> listarMetodosPago() {
        return metodoPagoRepo.findAll()
                .stream()
                .map(metodoPagoMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public MetodoPagoDto obtenerPorId(Byte id) {
        MetodoPago metodo = metodoPagoRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Metodo de pago no encontrado con ID: " + id));
        return metodoPagoMapper.toDto(metodo);
    }

    @Override
    @Transactional
    public MetodoPagoDto actualizarMetodoPago(Byte id, MetodoPagoDto dto) {
        MetodoPago metodo = metodoPagoRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Metodo de pago no encontrado con ID: " + id));
        metodo.setNombreMetodoPago(dto.getNombreMetodoPago());
        return metodoPagoMapper.toDto(metodoPagoRepo.save(metodo));
    }

    @Override
    @Transactional
    public void eliminarMetodoPago(Byte id) {
        if (!metodoPagoRepo.existsById(id)) {
            throw new EntityNotFoundException("Metodo de pago no encontrado con ID: " + id);
        }
        metodoPagoRepo.deleteById(id);
    }

}
