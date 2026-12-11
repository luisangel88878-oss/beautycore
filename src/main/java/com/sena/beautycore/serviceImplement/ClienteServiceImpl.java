package com.sena.beautycore.serviceImplement;



import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.sena.beautycore.dtos.ClienteDto;
import com.sena.beautycore.mappers.ClienteMapper;
import com.sena.beautycore.models.Cliente;
import com.sena.beautycore.repositoryes.ClienteRepository;
import com.sena.beautycore.service.ClienteService;




import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    @Override
    public ClienteDto guardar(ClienteDto dto) {
        Cliente cliente = clienteMapper.toEntidad(dto);
        cliente.setId(null);

        Cliente guardado = clienteRepository.save(cliente);
        return clienteMapper.toDto(guardado);
    }

    @Override
    public List<ClienteDto> listarTodos() {
        return clienteRepository.findAll()
                .stream()
                .map(clienteMapper::toDto)
                .toList();
    }

    @Override
    public ClienteDto buscarPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el cliente con ID: " + id));

        return clienteMapper.toDto(cliente);
    }

    @Override
    public ClienteDto actualizar(Long id, ClienteDto dto) {
        Cliente existente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el cliente con ID: " + id));

        existente.setNumIde(dto.getNumIden());
        existente.setNom(dto.getNomb());
        existente.setApe(dto.getApell());
        existente.setCorr(dto.getCorre());
        existente.setDir(dto.getDirec());
        existente.setFechaNac(dto.getFechaNaci());
        existente.setTel(dto.getTele());

        Cliente actualizado = clienteRepository.save(existente);
        return clienteMapper.toDto(actualizado);
    }

    @Override
    public void eliminar(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el cliente con ID: " + id));

        clienteRepository.delete(cliente);
    }
}
