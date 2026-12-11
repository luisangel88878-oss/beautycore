package com.sena.beautycore.serviceImplement.catalogo;


import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import com.sena.beautycore.dtos.catalogo.DetalleIngresoDto;
import com.sena.beautycore.mappers.catalogo.DetalleIngresoMapper;
import com.sena.beautycore.models.catalogo.DetalleIngreso;
import com.sena.beautycore.repositoryes.DetalleIngresoRepository;
import com.sena.beautycore.service.catalogo.DetalleIngresoService;


@Service
@RequiredArgsConstructor
public class DetalleIngresoServiceImpl implements DetalleIngresoService {

    private final DetalleIngresoRepository detalleIngresoRepository;
    private final DetalleIngresoMapper detalleIngresoMapper;

    // 1. Guardar detalle de ingreso
    @Override
    public DetalleIngresoDto guardar(DetalleIngresoDto detalleIngresoDto) {

        DetalleIngreso detalle = detalleIngresoMapper.toEntidad(detalleIngresoDto);

        return detalleIngresoMapper.toDto(
                detalleIngresoRepository.save(detalle));
    }

    // 2. Listar todos los detalles de ingreso
    @Override
    public List<DetalleIngresoDto> listarTodos() {

        return detalleIngresoRepository.findAll()
                .stream()
                .map(detalleIngresoMapper::toDto)
                .toList();
    }

    // 3. Buscar detalle de ingreso por ID
    @Override
    public DetalleIngresoDto buscarPorId(Long id) {

        DetalleIngreso detalle = detalleIngresoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el detalle de ingreso con ID: " + id));

        return detalleIngresoMapper.toDto(detalle);
    }

    // 4. Actualizar detalle de ingreso
    @Override
    public DetalleIngresoDto actualizar(Long id, DetalleIngresoDto detalleIngresoDto) {

        DetalleIngreso detalleExistente = detalleIngresoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el detalle de ingreso con ID: " + id));

        detalleExistente.setCantidad(detalleIngresoDto.getCantidad());

        return detalleIngresoMapper.toDto(
                detalleIngresoRepository.save(detalleExistente));
    }

    // 5. Eliminar detalle de ingreso
    @Override
    public void eliminar(Long id) {

        DetalleIngreso detalle = detalleIngresoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el detalle de ingreso con ID: " + id));

        detalleIngresoRepository.delete(detalle);
    }
}

