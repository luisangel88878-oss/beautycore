package com.sena.beautycore.serviceImplement;


import com.sena.beautycore.dtos.AdministradorDto;
import com.sena.beautycore.mappers.AdministradorMapper;
import com.sena.beautycore.models.Administrador;
import com.sena.beautycore.repositoryes.AdministradorRepository;
import com.sena.beautycore.service.AdministradorService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdministradorServiceImpl implements AdministradorService {

    private final AdministradorRepository administradorRepository;
    private final AdministradorMapper administradorMapper;

    // 1. Guardar administrador
    @Override
    public AdministradorDto guardar(AdministradorDto administradorDto) {
        Administrador administrador = administradorMapper.toEntidad(administradorDto);
        administrador.setId(null);

        Administrador guardado = administradorRepository.save(administrador);
        return administradorMapper.toDto(guardado);
    }

    // 2. Listar administradores
    @Override
    public List<AdministradorDto> listarTodos() {
        return administradorRepository.findAll()
                .stream()
                .map(administradorMapper::toDto)
                .toList();
    }

    // 3. Buscar por ID
    @Override
    public AdministradorDto buscarPorId(long id) {
        Administrador administrador = administradorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el administrador con ID: " + id));

        return administradorMapper.toDto(administrador);
    }

    // 4. Actualizar administrador
    @Override
    public AdministradorDto actualizar(Long id, AdministradorDto dto) {
        Administrador existente = administradorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el administrador con ID: " + id));

        existente.setNumIde(dto.getNumIden());
        existente.setNom(dto.getNomb());
        existente.setApe(dto.getApell());
        existente.setCorr(dto.getCorre());
        existente.setDir(dto.getDirec());
        existente.setFechaNac(dto.getFechaNaci());
        existente.setTel(dto.getTele());

        Administrador actualizado = administradorRepository.save(existente);
        return administradorMapper.toDto(actualizado);
    }

    // 5. Eliminar administrador
    @Override
    public void eliminar(Long id) {
        Administrador administrador = administradorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el administrador con ID: " + id));

        administradorRepository.delete(administrador);
    }

    // 6. Guardar varios administradores
    @Override
    public List<AdministradorDto> guardarTodos(List<AdministradorDto> dtos) {
        List<Administrador> administradores = dtos.stream()
                .map(administradorMapper::toEntidad)
                .peek(administrador -> administrador.setId(null))
                .toList();

        return administradorRepository.saveAll(administradores)
                .stream()
                .map(administradorMapper::toDto)
                .toList();
    }
}