package com.sena.beautycore.serviceImplement.devoluciones;


import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.beautycore.dtos.devoluciones.DevolucionesDto;
import com.sena.beautycore.mappers.devoluciones.DevolucionesMapper;
import com.sena.beautycore.models.devoluciones.Devoluciones;
import com.sena.beautycore.repositoryes.DevolucionesRepository;
import com.sena.beautycore.service.devoluciones.DevolucionesService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;



@Service
@RequiredArgsConstructor
public class DevolucionesServiceImpl implements DevolucionesService {

    private final DevolucionesRepository devolucionesRepository;
    private final DevolucionesMapper devolucionesMapper;

    // 1. Registrar una nueva devolución
    @Override
    public DevolucionesDto crear(DevolucionesDto dto) {

        Devoluciones devolucion = devolucionesMapper.toEntidad(dto);

        return devolucionesMapper.toDto(
                devolucionesRepository.save(devolucion));
    }

    // 2. Listar todas las devoluciones
    @Override
    public List<DevolucionesDto> listarTodas() {

        return devolucionesRepository.findAll()
                .stream()
                .map(devolucionesMapper::toDto)
                .toList();
    }

    // 3. Consultar devolución por ID
    @Override
    public DevolucionesDto buscarPorId(Integer id) {

        Devoluciones devolucion = devolucionesRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la devolución con ID: " + id));

        return devolucionesMapper.toDto(devolucion);
    }

    // 4. Actualizar devolución
    @Override
    public DevolucionesDto actualizar(Integer id, DevolucionesDto dto) {

        Devoluciones devolucionExistente = devolucionesRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la devolución con ID: " + id));

        Devoluciones devolucion = devolucionesMapper.toEntidad(dto);

        devolucionExistente.setMetodoReembolso(devolucion.getMetodoReembolso());
        devolucionExistente.setFechaSolicitud(devolucion.getFechaSolicitud());
        devolucionExistente.setEstado(devolucion.getEstado());
        devolucionExistente.setFechaRegistro(devolucion.getFechaRegistro());
        devolucionExistente.setMontoReembolso(devolucion.getMontoReembolso());
        devolucionExistente.setMotivo(devolucion.getMotivo());
        devolucionExistente.setReembolsoAutorizado(devolucion.getReembolsoAutorizado());

        return devolucionesMapper.toDto(
                devolucionesRepository.save(devolucionExistente));
    }

    // 5. Eliminar devolución
    @Override
    public void eliminar(Integer id) {

        Devoluciones devolucion = devolucionesRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la devolución con ID: " + id));

        devolucionesRepository.delete(devolucion);
    }

    // 6. Validar motivo de devolución
    @Override
    public boolean validarMotivo(Integer devolucionesId) {

        Devoluciones devolucion = devolucionesRepository.findById(devolucionesId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la devolución con ID: " + devolucionesId));

        return devolucion.getMotivo() != null
                && !devolucion.getMotivo().trim().isEmpty();
    }

    // 7. Autorizar reembolso
    @Override
    public DevolucionesDto autorizarReembolso(Integer devolucionesId) {

        Devoluciones devolucion = devolucionesRepository.findById(devolucionesId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la devolución con ID: " + devolucionesId));

        devolucion.setReembolsoAutorizado(true);

        return devolucionesMapper.toDto(
                devolucionesRepository.save(devolucion));
    }
}
