package com.sena.beautycore.controllers.auth;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.beautycore.dtos.auth.LoginRequestDto;
import com.sena.beautycore.dtos.auth.UsuarioAuthResponseDto;
import com.sena.beautycore.service.auth.UsuarioAuthService;

// Documentación Swagger - OpenAPI
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")

@Tag(
    name = "Autenticación",
    description = "Operaciones para la autenticación de usuarios en el sistema Sky Heart"
)
public class AuthController {

    private final UsuarioAuthService usuarioAuthService;

    // ==================================================
    // 1. INICIAR SESIÓN
    // ==================================================

    @Operation(
        summary = "Iniciar sesión",
        description = """
                Permite a los usuarios iniciar sesión
                en el sistema Sky Heart.

                Recibe las credenciales de acceso y
                verifica la información del usuario.

                Si las credenciales son correctas,
                retorna la información del usuario autenticado.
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
            responseCode = "400",
            description = "Datos de entrada inválidos"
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
    public ResponseEntity<UsuarioAuthResponseDto> login(
            @Valid @RequestBody LoginRequestDto request) {

        UsuarioAuthResponseDto respuesta =
                usuarioAuthService.login(request);

        return ResponseEntity.ok(respuesta);
    }
}

