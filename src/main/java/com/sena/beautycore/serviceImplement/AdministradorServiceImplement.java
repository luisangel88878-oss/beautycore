package com.sena.beautycore.serviceImplement;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.beautycore.dtos.AdministradorDto;
import com.sena.beautycore.dtos.AdministradorDtoResponse;
import com.sena.beautycore.mappers.AdministradorMapper;
import com.sena.beautycore.models.Administrador;
import com.sena.beautycore.models.Ciudad;
import com.sena.beautycore.models.Genero;
import com.sena.beautycore.models.TipoDocumento;
import com.sena.beautycore.models.auth.Rol;
import com.sena.beautycore.models.auth.UsuarioAuth;
import com.sena.beautycore.models.auth.UsuarioAuthRol;
import com.sena.beautycore.repositoryes.AdministradorRepository;
import com.sena.beautycore.repositoryes.CiudadRepository;
import com.sena.beautycore.repositoryes.GeneroRepository;
import com.sena.beautycore.repositoryes.RolRepository;
import com.sena.beautycore.repositoryes.TipoDocumentoRepository;
import com.sena.beautycore.repositoryes.UsuarioAuthRepository;
import com.sena.beautycore.repositoryes.UsuarioAuthRolRepository;
import com.sena.beautycore.repositoryes.UsuarioRepository;
import com.sena.beautycore.service.AdministradorService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 

public class AdministradorServiceImplement implements AdministradorService{

    private final AdministradorRepository adminrepo;
    private final AdministradorMapper administradorMapper;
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
public AdministradorDtoResponse guardar(AdministradorDto administradorDto){

    // 1. Validar que el tipo de documento exista
        TipoDocumento tipoDocumento = tipoDocumentoRepository
                .findById(administradorDto.getTipoDoc())
                .orElseThrow(() -> new EntityNotFoundException("Tipo de documento no encontrado"));

        // 2. Validar que el documento no esté registrado en ningún usuario
        if (usuarioRepository.existsByTipoDocAndNumDoc(tipoDocumento, administradorDto.getNumDoc())) {
            throw new IllegalArgumentException("El documento ya se encuentra registrado");
        }

        // 3. Validar que la ciudad exista
        Ciudad ciudad = ciudadRepository.findById(administradorDto.getCiudad())
                .orElseThrow(() -> new EntityNotFoundException("Ciudad no encontrada"));

        // 4. Validar que el genero exista
        Genero genero = generorepo.findById(administradorDto.getGenero())
        .orElseThrow(() -> new EntityNotFoundException("Género no encontrado"));

        // 5. Validar que el username no exista
        if (usuarioAuthRepository.existsByUser(administradorDto.getUser())) {
            throw new IllegalArgumentException("El nombre de usuario ya está registrado");
        }

        // 6. Convertir DTO a Entidad y asignar relaciones
        Administrador administrador = administradorMapper.toEntidad(administradorDto);
        administrador.setId(null);
        administrador.setTipoDoc(tipoDocumento);
        administrador.setCiudad(ciudad);
        administrador.setGenero(genero);

        // Si en el DTO no envían fecha de ingreso, se asigna la fecha actual
        if (administrador.getFechaIngreso() == null) {
            administrador.setFechaIngreso(LocalDate.now());
        }

        // 7. Guardar Administrador
        Administrador administradorGuardado = adminrepo.save(administrador);

        // 8. Crear cuenta de autenticación
        UsuarioAuth auth = UsuarioAuth.builder()
                .usuario(administradorGuardado)
                .user(administradorDto.getUser())
                .pass(passwordEncoder.encode(administradorDto.getPassword()))
                .habilitado(administradorDto.getActivo() != null ? administradorDto.getActivo() : true)
                .build();

        usuarioAuthRepository.save(auth);

        // 9. Buscar el rol de administrador en la base de datos
        Rol rolAdmin = rolRepository.findByNom_rol("ROLE_ADMIN")
                .orElseThrow(() -> new EntityNotFoundException("Rol de administrador no encontrado"));

        // 10. Registrar asignación del rol
        UsuarioAuthRol asignacion = UsuarioAuthRol.builder()
                .usuarioAuth(auth)
                .rol(rolAdmin)
                .activo(administradorDto.getActivo() != null ? administradorDto.getActivo() : true)
                .fechaAsignacion(LocalDateTime.now())
                .observacion("Rol asignado automáticamente al registrar el administrador")
                .build();

        usuarioAuthRolRepository.save(asignacion);

        return administradorMapper.toDto(administradorGuardado);
    }

    
    @Override
    @Transactional(readOnly = true)
    public List<AdministradorDtoResponse> listarTodos() {
        return adminrepo.findAll()
                .stream()
                .map(administradorMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AdministradorDtoResponse buscarId(Long id) {
        Administrador administrador = adminrepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("No se encontró administrador con id: " + id));

        return administradorMapper.toDto(administrador);
    }

    @Override
    @Transactional(readOnly = true)
    public AdministradorDtoResponse buscarPorDocumento(Byte tipoDocId, String numDoc) {
        Administrador administrador = adminrepo
                .findByTipoDocIdAndNumDoc(tipoDocId, numDoc)
                .orElseThrow(
                        () -> new EntityNotFoundException("Administrador no encontrado con el documento indicado"));

        return administradorMapper.toDto(administrador);
    }

    @Override
    public AdministradorDtoResponse actualizar(Long id, AdministradorDto administradorDto) {
        Administrador existente = adminrepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("No se encontró el administrador con ID: " + id));

        Ciudad ciudad = ciudadRepository.findById(administradorDto.getCiudad())
                .orElseThrow(() -> new EntityNotFoundException("Ciudad no encontrada"));

        // Actualizar datos heredados de Usuario
        existente.setNom(administradorDto.getNomb());
        existente.setApe(administradorDto.getApell());
        existente.setDir(administradorDto.getDirec());
        existente.setTel(administradorDto.getTele());
        existente.setCorreo(administradorDto.getCorreo());
        existente.setCiudad(ciudad);

        // Actualizar fechaIngreso solo si la envían en la petición
        if (administradorDto.getFechaIngreso() != null) {
            existente.setFechaIngreso(administradorDto.getFechaIngreso());
        }

        Administrador actualizado = adminrepo.save(existente);

        return administradorMapper.toDto(actualizado);
    }

    @Override
    public void eliminar(Long id) {
        if (!adminrepo.existsById(id)) {
            throw new EntityNotFoundException("No se encontró administrador con id: " + id);
        }
        adminrepo.deleteById(id);
    }
}

