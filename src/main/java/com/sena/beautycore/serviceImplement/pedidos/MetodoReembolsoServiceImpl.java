package com.sena.beautycore.serviceImplement.pedidos;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.beautycore.dtos.devoluciones.MetodoReembolsoDto;
import com.sena.beautycore.mappers.devoluciones.MetodoReembolsoMapper;
import com.sena.beautycore.models.devoluciones.MetodoReembolso;
import com.sena.beautycore.repositoryes.MetodoReembolsoRepository;
import com.sena.beautycore.service.devoluciones.MetodoReembolsoService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class MetodoReembolsoServiceImpl implements MetodoReembolsoService {

    private final MetodoReembolsoRepository metodoReembolsoRepository;
    private final MetodoReembolsoMapper metodoReembolsoMapper;

    @Override
    public List<MetodoReembolsoDto> listarTodos() {
        return metodoReembolsoRepository.findAll()
                .stream()
                .map(metodoReembolsoMapper::toDto)
                .toList();
    }

    @Override
    public List<MetodoReembolsoDto> listarActivos() {
        return metodoReembolsoRepository.findByActTrue()
                .stream()
                .map(metodoReembolsoMapper::toDto)
                .toList();
    }

    @Override
    public MetodoReembolsoDto buscarPorId(Integer id) {
        MetodoReembolso entidad = metodoReembolsoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el método de reembolso con ID: " + id));

        return metodoReembolsoMapper.toDto(entidad);
    }

    @Override
    public MetodoReembolsoDto guardar(MetodoReembolsoDto dto) {
        MetodoReembolso entidad = metodoReembolsoMapper.toEntidad(dto);
        entidad.setIdMetReem(null);

        if (entidad.getAct() == null) {
            entidad.setAct(true);
        }

        return metodoReembolsoMapper.toDto(
                metodoReembolsoRepository.save(entidad));
    }

    @Override
    public MetodoReembolsoDto actualizar(Integer id, MetodoReembolsoDto dto) {
        MetodoReembolso existente = metodoReembolsoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el método de reembolso con ID: " + id));

        MetodoReembolso datos = metodoReembolsoMapper.toEntidad(dto);

        existente.setNomb(datos.getNomb());
        existente.setDesc(datos.getDesc());

        if (datos.getAct() != null) {
            existente.setAct(datos.getAct());
        }

        return metodoReembolsoMapper.toDto(
                metodoReembolsoRepository.save(existente));
    }

    @Override
    public void eliminar(Integer id) {
        MetodoReembolso entidad = metodoReembolsoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el método de reembolso con ID: " + id));

        metodoReembolsoRepository.delete(entidad);
    }
}
