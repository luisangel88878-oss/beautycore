package com.sena.beautycore.serviceImplement.pedidos;


import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.beautycore.dtos.pedidos.MetodoPagoDto;
import com.sena.beautycore.mappers.pedidos.MetodoPagoMapper;
import com.sena.beautycore.models.pedidos.MetodoPago;
import com.sena.beautycore.repositoryes.MetodoPagoRepository;
import com.sena.beautycore.service.pedidos.MetodoPagoService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;



@Service
@RequiredArgsConstructor
public class MetodoPagoServiceImpl implements MetodoPagoService {

    private final MetodoPagoRepository metodoPagoRepository;
    private final MetodoPagoMapper metodoPagoMapper;

    // 1. Registrar un nuevo método de pago
    @Override
    public MetodoPagoDto guardar(MetodoPagoDto metodoPagoDto) {

        MetodoPago metodoPago = metodoPagoMapper.toEntidad(metodoPagoDto);

        metodoPago.setId_Metodo_Pago(null);

        return metodoPagoMapper.toDto(
                metodoPagoRepository.save(metodoPago));
    }

    // 2. Listar todos los métodos de pago
    @Override
    public List<MetodoPagoDto> listarTodos() {

        return metodoPagoRepository.findAll()
                .stream()
                .map(metodoPagoMapper::toDto)
                .toList();
    }

    // 3. Consultar método de pago por ID
    @Override
    public MetodoPagoDto buscarPorId(Integer id) {

        MetodoPago metodoPago = metodoPagoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el método de pago con ID: " + id));

        return metodoPagoMapper.toDto(metodoPago);
    }

    // 4. Actualizar método de pago
    @Override
    public MetodoPagoDto actualizar(Integer id, MetodoPagoDto metodoPagoDto) {

        MetodoPago metodoPagoExistente = metodoPagoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el método de pago con ID: " + id));

        MetodoPago metodoPago = metodoPagoMapper.toEntidad(metodoPagoDto);

        metodoPagoExistente.setNombreMetodoPago(metodoPago.getNombreMetodoPago());

        return metodoPagoMapper.toDto(
                metodoPagoRepository.save(metodoPagoExistente));
    }

    // 5. Eliminar método de pago
    @Override
    public void eliminar(Integer id) {

        MetodoPago metodoPago = metodoPagoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el método de pago con ID: " + id));

        metodoPagoRepository.delete(metodoPago);
    }
}
