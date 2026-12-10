package com.sena.beautycore.serviceImplement;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.beautycore.dtos.DomiciliarioDto;
import com.sena.beautycore.dtos.DomiciliarioDtoResponse;
import com.sena.beautycore.mappers.DomiciliarioMapper;
import com.sena.beautycore.models.Ciudad;
import com.sena.beautycore.models.Domiciliario;
import com.sena.beautycore.models.Genero;
import com.sena.beautycore.models.TipoDocumento;
import com.sena.beautycore.models.auth.Rol;
import com.sena.beautycore.models.auth.UsuarioAuth;
import com.sena.beautycore.models.auth.UsuarioAuthRol;
import com.sena.beautycore.repositoryes.CiudadRepository;
import com.sena.beautycore.repositoryes.DomiciliarioRepository;
import com.sena.beautycore.repositoryes.GeneroRepository;
import com.sena.beautycore.repositoryes.RolRepository;
import com.sena.beautycore.repositoryes.TipoDocumentoRepository;
import com.sena.beautycore.repositoryes.UsuarioAuthRepository;
import com.sena.beautycore.repositoryes.UsuarioAuthRolRepository;
import com.sena.beautycore.repositoryes.UsuarioRepository;
import com.sena.beautycore.service.DomiciliariosService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class DomiciliarioServiceImplement implements DomiciliariosService {

    private final DomiciliarioRepository domirepo;
    private final DomiciliarioMapper domiciliarioMapper;
    private final UsuarioRepository usuarioRepository;
    private final TipoDocumentoRepository tipoDocumentoRepository;
    private final CiudadRepository ciudadRepository;
    private final UsuarioAuthRepository usuarioAuthRepository;
    private final UsuarioAuthRolRepository usuarioAuthRolRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;
    private final GeneroRepository generorepo;

    @Override
    @Transactional 
    public DomiciliarioDtoResponse guardar(DomiciliarioDto domiciliarioDto) {

    // 1. Valida que el tipo de documento exista

    TipoDocumento tipoDocumento = tipoDocumentoRepository.findById(domiciliarioDto.getTipoDoc())
            .orElseThrow(() -> new EntityNotFoundException("Tipo de documento no encontrado"));

    // 2. Validar que el documento no esté registrado 

    if (usuarioRepository.existsByTipoDocAndNumDoc(
                tipoDocumento, domiciliarioDto.getNumDoc())) {
            throw new IllegalArgumentException("El documento ya se encuentra registrado");
        }

    // 3. Validar que la ciudad exista

    Ciudad ciudad = ciudadRepository.findById(domiciliarioDto.getCiudad())
        .orElseThrow(() -> new EntityNotFoundException("Ciudad no encontrada"));

    // 4. Validar que el username no existe

    if (usuarioAuthRepository.existsByUser(domiciliarioDto.getUser())) {
            throw new IllegalArgumentException("El nombre de usuario ya está registrado");
        }
    
    // 5 Validar que el genero exista
    Genero genero = generorepo.findById(domiciliarioDto.getGenero())
            .orElseThrow(() -> new EntityNotFoundException("Género no encontrado"));

    // 5. Convertir DTO a Entidad

    Domiciliario domiciliario = domiciliarioMapper.toEntidad(domiciliarioDto);
        domiciliario.setId(null);
        domiciliario.setTipoDoc(tipoDocumento);
        domiciliario.setCiudad(ciudad);
        domiciliario.setGenero(genero);


    // 6. Guardar Domiciliario en Base de datos

        Domiciliario domiciliarioGuardado = domirepo.save(domiciliario);


    // 7. Crear cuenta de autenticación

        UsuarioAuth auth = UsuarioAuth.builder()
                .usuario(domiciliarioGuardado)
                .user(domiciliarioDto.getUser())
                .pass(passwordEncoder.encode(domiciliarioDto.getPassword()))
                .habilitado(true)
                .build();

        usuarioAuthRepository.save(auth);


    // 8. Buscar el rol de domiciliario en la base de datos
        Rol rolDomiciliario = rolRepository.findByNom_rol("ROLE_DOMICILIARIO")
                .orElseThrow(() -> new EntityNotFoundException("Rol de domiciliario no encontrado"));

        // 9. Registrar asignación del rol
        UsuarioAuthRol asignacion = UsuarioAuthRol.builder()
                .usuarioAuth(auth)
                .rol(rolDomiciliario)
                .activo(true)
                .fechaAsignacion(LocalDateTime.now())
                .observacion("Rol asignado automáticamente al registrar el domiciliario")
                .build();

        usuarioAuthRolRepository.save(asignacion);

        return domiciliarioMapper.toDto(domiciliarioGuardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DomiciliarioDtoResponse> listarTodos(){
        return domirepo.findAll()
        .stream()
        .map(domiciliarioMapper::toDto)
        .toList();
    
    }

    @Override
    @Transactional(readOnly = true)
    public DomiciliarioDtoResponse buscaDomId(Long id) {
        Domiciliario domiciliario = domirepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("No se encontró domiciliario con id: " + id));

        return domiciliarioMapper.toDto(domiciliario);
    }

    @Override
    @Transactional(readOnly = true)
    public DomiciliarioDtoResponse buscarPorDocumento(Byte tipoDocId, String numDoc) {
        Domiciliario domiciliario = domirepo
                .findByTipoDocIdAndNumDoc(tipoDocId, numDoc)
                .orElseThrow(() -> new EntityNotFoundException("Domiciliario no encontrado con el documento indicado"));

        return domiciliarioMapper.toDto(domiciliario);
    }

    @Override
    @Transactional
    public DomiciliarioDtoResponse actualizar(Long id, DomiciliarioDto domiciliarioDto) {
        Domiciliario existente = domirepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("No se encontró el domiciliario con ID: " + id));

        Ciudad ciudad = ciudadRepository.findById(domiciliarioDto.getCiudad())
                .orElseThrow(() -> new EntityNotFoundException("Ciudad no encontrada"));

        // Actualizar datos heredados de Usuario
        existente.setNom(domiciliarioDto.getNomb());
        existente.setApe(domiciliarioDto.getApell());
        existente.setDir(domiciliarioDto.getDirec());
        existente.setTel(domiciliarioDto.getTele());
        existente.setCiudad(ciudad);

        // Actualizar datos propios de Domiciliario
        existente.setTipoVehiculo(domiciliarioDto.getTipoVehi());
        existente.setPlaca(domiciliarioDto.getPlaca());
        existente.setZonaEntrega(domiciliarioDto.getZonaEntre());

        Domiciliario actualizado = domirepo.save(existente);

        return domiciliarioMapper.toDto(actualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        if (!domirepo.existsById(id)) {
            throw new EntityNotFoundException("No se encontró domiciliario con id: " + id);
        }
        domirepo.deleteById(id);
    }


}
