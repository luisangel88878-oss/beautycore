package com.sena.beautycore.controllers.auth;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.beautycore.dtos.auth.LoginRequestDto;
import com.sena.beautycore.dtos.auth.RegistroClienteDto;
import com.sena.beautycore.dtos.auth.UsuarioAuthCreateDto;
import com.sena.beautycore.dtos.auth.UsuarioAuthResponseDto;
import com.sena.beautycore.service.auth.UsuarioAuthService;

// Documentación Swagger - OpenAPI
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/usuarios-auth")
@RequiredArgsConstructor

// Documentación general del controlador
@Tag(name = "Autenticación", description = "Operaciones para el registro de credenciales e inicio de sesión de los usuarios de Sky Heart")
public class UsuarioAuthController {

    private final UsuarioAuthService usuarioAuthService;

    // ==================================================
    // 1. REGISTRAR CREDENCIALES DE USUARIO
    // ==================================================

    @Operation(
        summary = "Registrar credenciales de usuario",
        description = """
                Permite registrar las credenciales de acceso
                de un usuario en el sistema Sky Heart.

                Recibe los datos necesarios para crear
                las credenciales del usuario.

                Si el registro es exitoso, retorna la
                información de las credenciales creadas.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Credenciales registradas correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = UsuarioAuthResponseDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos inválidos o usuario no permitido"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/registro")
    public ResponseEntity<?> crear(@RequestBody UsuarioAuthCreateDto dto) {

        try {
            UsuarioAuthResponseDto respuesta = usuarioAuthService.guardar(dto);

            return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ==================================================
    // 1B. REGISTRAR CLIENTE NUEVO
    // ==================================================

    @Operation(
        summary = "Registrar cliente nuevo",
        description = """
                Permite registrar un nuevo cliente en el sistema Sky Heart,
                creando tanto su perfil de usuario como sus credenciales
                de acceso con el rol ROLE_CLIENTE.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Cliente registrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = UsuarioAuthResponseDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos inválidos o correo ya registrado"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Rol ROLE_CLIENTE no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/registro-cliente")
    public ResponseEntity<?> registrarCliente(@RequestBody RegistroClienteDto dto) {

        try {
            UsuarioAuthResponseDto respuesta = usuarioAuthService.registrarCliente(dto);

            return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // ==================================================
    // 2. INICIAR SESIÓN
    // ==================================================

    @Operation(
        summary = "Iniciar sesión",
        description = """
                Permite a un usuario iniciar sesión en el
                sistema Sky Heart mediante sus credenciales.

                Verifica los datos de acceso y retorna
                la información del usuario autenticado.

                Si las credenciales son incorrectas,
                retorna un error de autenticación.

                Si el usuario se encuentra bloqueado,
                retorna un error de acceso prohibido.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Inicio de sesión exitoso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = UsuarioAuthResponseDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "401",
            description = "Credenciales incorrectas"
        ),

        @ApiResponse(
            responseCode = "403",
            description = "Usuario bloqueado o sin permiso para ingresar"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDto request) {

        try {
            UsuarioAuthResponseDto respuesta = usuarioAuthService.login(request);

            return ResponseEntity.ok(respuesta);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(e.getMessage());

        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(e.getMessage());
        }
    }
}
