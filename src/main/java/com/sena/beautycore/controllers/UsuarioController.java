package com.sena.beautycore.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.beautycore.dtos.UsuarioDto;
import com.sena.beautycore.service.UsuarioService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

// Documentación Swagger - OpenAPI
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor

@Tag(
    name = "Usuarios",
    description = "Operaciones para registrar, consultar, actualizar y eliminar usuarios del sistema"
)
public class UsuarioController {

    private final UsuarioService usuarioService;

    // ==================================================
    // 1. REGISTRAR NUEVO USUARIO
    // ==================================================

    @Operation(
        summary = "Registrar un nuevo usuario",
        description = """
                Permite registrar un nuevo usuario en el sistema.
                Recibe los datos del usuario mediante el cuerpo
                de la solicitud y valida la información enviada.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Usuario registrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = UsuarioDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos del usuario inválidos"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping
    public ResponseEntity<UsuarioDto> guardar(
            @Parameter(description = "Datos del usuario que se desea registrar")
            @Valid @RequestBody UsuarioDto usuarioDto) {

        UsuarioDto usuarioGuardado = usuarioService.guardar(usuarioDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(usuarioGuardado);
    }

    // ==================================================
    // 2. REGISTRAR MÚLTIPLES USUARIOS POR LOTE
    // ==================================================

    @Operation(
        summary = "Registrar múltiples usuarios por lote",
        description = """
                Permite registrar varios usuarios en una sola
                solicitud HTTP.
                Recibe una lista de objetos UsuarioDto y retorna
                la lista de usuarios registrados.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Usuarios registrados correctamente",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(
                    schema = @Schema(implementation = UsuarioDto.class)
                )
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Los datos de uno o varios usuarios son inválidos"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/lote")
    public ResponseEntity<List<UsuarioDto>> guardarTodos(
            @Parameter(description = "Lista de usuarios que se desean registrar")
            @Valid @RequestBody List<UsuarioDto> usuarioDtos) {

        List<UsuarioDto> usuariosGuardados =
                usuarioService.guardarTodos(usuarioDtos);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(usuariosGuardados);
    }

    // ==================================================
    // 3. LISTAR TODOS LOS USUARIOS
    // ==================================================

    @Operation(
        summary = "Listar todos los usuarios",
        description = """
                Retorna una lista con todos los usuarios
                registrados en el sistema.
                Si no existen usuarios, retorna una lista vacía.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Lista de usuarios consultada correctamente",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(
                    schema = @Schema(implementation = UsuarioDto.class)
                )
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping
    public ResponseEntity<List<UsuarioDto>> listarTodos() {
        return ResponseEntity.ok(usuarioService.listarTodos());
    }

    // ==================================================
    // 4. BUSCAR USUARIO POR ID
    // ==================================================

    @Operation(
        summary = "Buscar usuario por ID",
        description = """
                Permite consultar un usuario mediante su
                identificador único.
                El identificador se envía dentro del cuerpo
                de la solicitud en el atributo id.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Usuario encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = UsuarioDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador del usuario inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Usuario no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/buscar")
    public ResponseEntity<UsuarioDto> consultaIdpost(
            @Parameter(description = "DTO que contiene el identificador del usuario que se desea consultar")
            @RequestBody UsuarioDto dto) {

        UsuarioDto encontrado =
                usuarioService.buscarPorId(dto.getId());

        return ResponseEntity.ok(encontrado);
    }

    // ==================================================
    // 5. ACTUALIZAR USUARIO
    // ==================================================

    @Operation(
        summary = "Actualizar un usuario",
        description = """
                Permite modificar la información de un usuario
                existente mediante su identificador.
                Recibe los nuevos datos del usuario en el cuerpo
                de la solicitud.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Usuario actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = UsuarioDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos del usuario inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Usuario no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PutMapping("/actualizar")
    public ResponseEntity<UsuarioDto> actualizar(
            @Parameter(description = "Datos del usuario que se desea actualizar")
            @Valid @RequestBody UsuarioDto dto) {

        UsuarioDto usuarioActualizado =
                usuarioService.actualizar(dto.getId(), dto);

        return ResponseEntity.ok(usuarioActualizado);
    }

    // ==================================================
    // 6. ELIMINAR USUARIO
    // ==================================================

    @Operation(
        summary = "Eliminar un usuario",
        description = """
                Permite eliminar un usuario registrado
                mediante su identificador único.
                El identificador se envía dentro del cuerpo
                de la solicitud en el atributo id.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "204",
            description = "Usuario eliminado correctamente. No retorna contenido."
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador del usuario inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Usuario no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @DeleteMapping("/eliminar")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "DTO que contiene el identificador del usuario que se desea eliminar")
            @RequestBody UsuarioDto dto) {

        usuarioService.eliminar(dto.getId());

        return ResponseEntity.noContent().build();
    }
}