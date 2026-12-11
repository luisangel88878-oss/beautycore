package com.sena.beautycore.serviceImplement;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.beautycore.dtos.DomiciliarioDto;
import com.sena.beautycore.dtos.DomiciliarioDtoResponse;
import com.sena.beautycore.mappers.DomiciliarioMapper;
import com.sena.beautycore.models.Domiciliario;
import com.sena.beautycore.repositoryes.DomiciliarioRepository;
import com.sena.beautycore.service.DomiciliariosService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;



@Service
@RequiredArgsConstructor
public class DomiciliarioServiceImpl implements DomiciliariosService {

    private final DomiciliarioRepository domiciliarioRepository;
    private final DomiciliarioMapper domiciliarioMapper;

    // 1. Registrar un nuevo domiciliario
    @Override
    public DomiciliarioDtoResponse guardar(DomiciliarioDto domiciliarioDto) {

        Domiciliario domiciliario = domiciliarioMapper.toEntidad(domiciliarioDto);
        domiciliario.setId(null);

        return domiciliarioMapper.toDto(
                domiciliarioRepository.save(domiciliario));
    }

    // 2. Listar todos los domiciliarios
    @Override
    public List<DomiciliarioDtoResponse> listarTodos() {

        return domiciliarioRepository.findAll()
                .stream()
                .map(domiciliarioMapper::toDto)
                .toList();
    }

    // 3. Consultar domiciliario por ID
    @Override
    public DomiciliarioDtoResponse buscarPorId(Long id) {

        Domiciliario domiciliario = domiciliarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el domiciliario con ID: " + id));

        return domiciliarioMapper.toDto(domiciliario);
    }

    // 4. Actualizar domiciliario
    @Override
    public DomiciliarioDtoResponse actualizar(Long id, DomiciliarioDto domiciliarioDto) {

        Domiciliario domiciliarioExistente = domiciliarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el domiciliario con ID: " + id));

        Domiciliario domiciliario = domiciliarioMapper.toEntidad(domiciliarioDto);

        domiciliarioExistente.setZonaEntrega(domiciliario.getZonaEntrega());

        return domiciliarioMapper.toDto(
                domiciliarioRepository.save(domiciliarioExistente));
    }

    // 5. Eliminar domiciliario
    @Override
    public void eliminar(Long id) {

        Domiciliario domiciliario = domiciliarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el domiciliario con ID: " + id));

        domiciliarioRepository.delete(domiciliario);
    }
}
