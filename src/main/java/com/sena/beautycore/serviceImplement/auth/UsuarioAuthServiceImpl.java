package com.sena.beautycore.serviceImplement.auth;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.beautycore.dtos.auth.LoginRequestDto;
import com.sena.beautycore.dtos.auth.RegistroClienteDto;
import com.sena.beautycore.dtos.auth.UsuarioAuthCreateDto;
import com.sena.beautycore.dtos.auth.UsuarioAuthResponseDto;
import com.sena.beautycore.mappers.auth.UsuarioAuthMapper;
import com.sena.beautycore.models.Usuario;
import com.sena.beautycore.models.auth.Rol;
import com.sena.beautycore.models.auth.UsuarioAuth;
import com.sena.beautycore.models.auth.UsuarioAuthRol;
import com.sena.beautycore.repositoryes.RolRepository;
import com.sena.beautycore.repositoryes.UsuarioAuthRepository;
import com.sena.beautycore.repositoryes.UsuarioRepository;
import com.sena.beautycore.security.JwtService;
import com.sena.beautycore.service.auth.UsuarioAuthService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioAuthServiceImpl implements UsuarioAuthService {

    // Reglas de bloqueo por intentos fallidos
    private static final int MAX_INTENTOS = 5;
    private static final long MINUTOS_BLOQUEO = 15;

    private final UsuarioAuthRepository usuarioAuthRepository;
    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final UsuarioAuthMapper usuarioAuthMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    // ==================================================
    // 1. CREAR CREDENCIALES PARA UN USUARIO EXISTENTE
    // ==================================================
    @Override
    @Transactional
    public UsuarioAuthResponseDto guardar(UsuarioAuthCreateDto dto) {

        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el usuario con ID: " + dto.getUsuarioId()));

        if (usuarioAuthRepository.existsByUsuario_Id(dto.getUsuarioId())) {
            throw new IllegalArgumentException("El usuario ya tiene credenciales registradas");
        }

        if (usuarioAuthRepository.existsByUser(dto.getUser())) {
            throw new IllegalArgumentException("El nombre de usuario ya está registrado");
        }

        if (dto.getRoles() == null || dto.getRoles().isEmpty()) {
            throw new IllegalArgumentException("Debe asignar al menos un rol");
        }

        UsuarioAuth usuarioAuth = UsuarioAuth.builder()
                .usuario(usuario)
                .user(dto.getUser())
                .pass(passwordEncoder.encode(dto.getPass()))
                .habilitado(dto.getHabilitado() == null || dto.getHabilitado())
                .intentosFallidos(0)
                .build();

        Set<UsuarioAuthRol> relaciones = new HashSet<>();

        for (String nombreRol : dto.getRoles()) {
            String nombre = nombreRol.trim().toUpperCase(Locale.ROOT);

            Rol rol = rolRepository.findByNombre(nombre)
                    .orElseThrow(() -> new EntityNotFoundException(
                            "No se encontró el rol: " + nombre));

            relaciones.add(crearRelacion(usuarioAuth, rol));
        }

        usuarioAuth.setRoles(relaciones);

        return usuarioAuthMapper.toResponseDto(usuarioAuthRepository.save(usuarioAuth));
    }

    // ==================================================
    // 2. REGISTRAR CLIENTE (usuario + credenciales + ROLE_CLIENTE)
    // ==================================================
    @Override
    @Transactional
    public UsuarioAuthResponseDto registrarCliente(RegistroClienteDto dto) {

        if (dto.getCorreo() == null || dto.getCorreo().isBlank()) {
            throw new IllegalArgumentException("El correo es obligatorio");
        }
        if (dto.getPassword() == null || dto.getPassword().length() < 6) {
            throw new IllegalArgumentException("La contraseña debe tener al menos 6 caracteres");
        }

        String correo = dto.getCorreo().trim();

        if (usuarioAuthRepository.existsByUser(correo) || usuarioRepository.existsByCorr(correo)) {
            throw new IllegalArgumentException("El correo ya está registrado");
        }

        String documento = recortar(dto.getNumeroDocumento(), 10, "0");
        if (usuarioRepository.existsByNumIde(documento)) {
            throw new IllegalArgumentException("El número de documento ya está registrado");
        }

        // El DTO trae el nombre completo en un solo campo: lo separamos en nombre y apellido
        String completo = dto.getNombreCompleto() != null ? dto.getNombreCompleto().trim() : "Cliente";
        String[] partes = completo.split("\\s+", 2);
        String nombre = partes[0];
        String apellido = partes.length > 1 ? partes[1] : "Usuario";

        String passwordHash = passwordEncoder.encode(dto.getPassword());

        Usuario usuario = Usuario.builder()
                .numIde(documento)
                .nom(recortar(nombre, 60, "Cliente"))
                .ape(recortar(apellido, 60, "Usuario"))
                .corr(recortar(correo, 60, correo))
                .dir(recortar(dto.getDireccion(), 20, "Por definir"))
                .barrio(recortar(dto.getBarrio(), 60, null))
                .localidad(recortar(dto.getLocalidad(), 60, null))
                .fechaNac(recortar(dto.getFechaNacimiento(), 10, ""))
                .tel(recortar(dto.getCelular() != null ? dto.getCelular().replaceAll("\\s+", "") : null,
                        10, "0000000000"))
                .contraseña(passwordHash)
                .build();

        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        Rol rolCliente = rolRepository.findByNombre("ROLE_CLIENTE")
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el rol: ROLE_CLIENTE (ejecuta el script de roles)"));

        UsuarioAuth usuarioAuth = UsuarioAuth.builder()
                .usuario(usuarioGuardado)
                .user(correo)
                .pass(passwordHash)
                .habilitado(true)
                .intentosFallidos(0)
                .build();

        Set<UsuarioAuthRol> relaciones = new HashSet<>();
        relaciones.add(crearRelacion(usuarioAuth, rolCliente));
        usuarioAuth.setRoles(relaciones);

        return usuarioAuthMapper.toResponseDto(usuarioAuthRepository.save(usuarioAuth));
    }

    // ==================================================
    // 3. LISTAR / BUSCAR
    // ==================================================
    @Override
    @Transactional(readOnly = true)
    public List<UsuarioAuthResponseDto> listarTodos() {
        return usuarioAuthRepository.findAll()
                .stream()
                .map(usuarioAuthMapper::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioAuthResponseDto buscarPorId(Long id) {
        UsuarioAuth auth = usuarioAuthRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el usuario de autenticación con ID: " + id));
        return usuarioAuthMapper.toResponseDto(auth);
    }

    // ==================================================
    // 4. INICIAR SESIÓN (devuelve el token JWT)
    // ==================================================
    // noRollbackFor: si la contraseña es incorrecta lanzamos una excepción,
    // pero igual queremos que el contador de intentos fallidos quede guardado.
    @Override
    @Transactional(noRollbackFor = IllegalArgumentException.class)
    public UsuarioAuthResponseDto login(LoginRequestDto request) {

        if (request == null || request.getUser() == null || request.getUser().isBlank()
                || request.getPass() == null || request.getPass().isBlank()) {
            throw new IllegalArgumentException("Debe ingresar usuario y contraseña");
        }

        UsuarioAuth auth = usuarioAuthRepository.findByUser(request.getUser().trim())
                .orElseThrow(() -> new IllegalArgumentException("Credenciales inválidas"));

        // Cuenta bloqueada o deshabilitada
        if (!auth.isHabilitado()) {
            LocalDateTime hasta = auth.getBloqueadoHasta();

            if (hasta != null && LocalDateTime.now().isAfter(hasta)) {
                // El bloqueo ya venció: reactivamos la cuenta
                auth.setHabilitado(true);
                auth.setBloqueadoHasta(null);
                auth.setIntentosFallidos(0);
            } else if (hasta != null) {
                throw new IllegalArgumentException("Tu cuenta está bloqueada hasta " + hasta);
            } else {
                throw new IllegalArgumentException("Tu cuenta se encuentra deshabilitada");
            }
        }

        // Contraseña incorrecta
        if (!passwordEncoder.matches(request.getPass(), auth.getPass())) {
            int fallos = (auth.getIntentosFallidos() == null ? 0 : auth.getIntentosFallidos()) + 1;
            auth.setIntentosFallidos(fallos);

            if (fallos >= MAX_INTENTOS) {
                auth.setHabilitado(false);
                auth.setBloqueadoHasta(LocalDateTime.now().plusMinutes(MINUTOS_BLOQUEO));
            }

            usuarioAuthRepository.save(auth);
            throw new IllegalArgumentException("Credenciales inválidas");
        }

        // Login correcto
        auth.setIntentosFallidos(0);
        auth.setBloqueadoHasta(null);
        usuarioAuthRepository.save(auth);

        UsuarioAuthResponseDto respuesta = usuarioAuthMapper.toResponseDto(auth);

        // ¡Importante! Aquí se genera el JWT que el frontend enviará en cada petición
        respuesta.setToken(jwtService.generarToken(auth.getUser()));
        respuesta.setTipoToken("Bearer");

        return respuesta;
    }

    // ==================================================
    // 5. ELIMINAR
    // ==================================================
    @Override
    @Transactional
    public void eliminar(Long id) {
        UsuarioAuth usuarioAuth = usuarioAuthRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el usuario de autenticación con ID: " + id));
        usuarioAuthRepository.delete(usuarioAuth);
    }

    // ==================================================
    // MÉTODOS AUXILIARES
    // ==================================================

    // Crea la relación usuario <-> rol
    private UsuarioAuthRol crearRelacion(UsuarioAuth usuarioAuth, Rol rol) {
        return UsuarioAuthRol.builder()
                .usuarioAuth(usuarioAuth)
                .rol(rol)
                .activo(true)
                .fechaAsignacion(LocalDateTime.now())
                .build();
    }

    // Limpia un texto y lo corta al máximo permitido por la base de datos
    private String recortar(String texto, int maximo, String valorPorDefecto) {
        if (texto == null || texto.isBlank()) {
            return valorPorDefecto;
        }
        String limpio = texto.trim();
        return limpio.length() > maximo ? limpio.substring(0, maximo) : limpio;
    }
}