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

import com.sena.beautycore.dtos.GeneroDto;
import com.sena.beautycore.service.GeneroService;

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
@RequestMapping("/api/generos")
@RequiredArgsConstructor

@Tag(
    name = "Géneros",
    description = "Operaciones para registrar, consultar, actualizar y eliminar géneros de los usuarios"
)
public class GeneroController {

    private final GeneroService generoService;

    // ==================================================
    // 1. REGISTRAR NUEVO GÉNERO
    // ==================================================

    @Operation(
        summary = "Registrar un nuevo género",
        description = """
                Permite registrar un nuevo género en el sistema.
                Recibe los datos del género mediante el cuerpo
                de la solicitud y valida la información enviada.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Género registrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = GeneroDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos del género inválidos"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping
    public ResponseEntity<GeneroDto> guardar(
            @Parameter(description = "Datos del género que se desea registrar")
            @Valid @RequestBody GeneroDto generoDto) {

        GeneroDto generoGuardado = generoService.crearGenero(generoDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(generoGuardado);
    }

    // ==================================================
    // 2. LISTAR TODOS LOS GÉNEROS
    // ==================================================

    @Operation(
        summary = "Listar todos los géneros",
        description = """
                Retorna una lista con todos los géneros
                registrados en el sistema.
                Si no existen registros, retorna una lista vacía.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Lista de géneros consultada correctamente",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(
                    schema = @Schema(implementation = GeneroDto.class)
                )
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping
    public ResponseEntity<List<GeneroDto>> listarTodos() {
        return ResponseEntity.ok(generoService.listarGeneros());
    }

    // ==================================================
    // 3. CONSULTAR GÉNERO POR ID
    // ==================================================

    @Operation(
        summary = "Consultar género por ID",
        description = """
                Permite buscar un género mediante su
                identificador único.
                El identificador se envía dentro del cuerpo
                de la solicitud en el atributo idGenero.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Género encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = GeneroDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador del género inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Género no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/buscar")
    public ResponseEntity<GeneroDto> consultaIdPost(
            @Parameter(description = "DTO que contiene el identificador del género que se desea consultar")
            @RequestBody GeneroDto dto) {

        GeneroDto encontrado =
                generoService.buscarPorId(dto.getIdGenero());

        return ResponseEntity.ok(encontrado);
    }

    // ==================================================
    // 4. ACTUALIZAR GÉNERO
    // ==================================================

    @Operation(
        summary = "Actualizar un género",
        description = """
                Permite modificar la información de un género
                existente mediante su identificador.
                Recibe los nuevos datos del género en el cuerpo
                de la solicitud.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Género actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = GeneroDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos del género inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Género no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PutMapping("/actualizar")
    public ResponseEntity<GeneroDto> actualizar(
            @Parameter(description = "Datos del género que se desea actualizar")
            @Valid @RequestBody GeneroDto dto) {

        GeneroDto generoActualizado =
                generoService.actualizarGenero(dto.getIdGenero(), dto);

        return ResponseEntity.ok(generoActualizado);
    }

    // ==================================================
    // 5. ELIMINAR GÉNERO
    // ==================================================

    @Operation(
        summary = "Eliminar un género",
        description = """
                Permite eliminar un género registrado
                mediante su identificador único.
                El identificador se envía dentro del cuerpo
                de la solicitud en el atributo idGenero.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Género eliminado correctamente",
            content = @Content(
                mediaType = "text/plain",
                schema = @Schema(
                    type = "string",
                    example = "Género eliminado correctamente"
                )
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador del género inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Género no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @DeleteMapping("/eliminar")
    public ResponseEntity<String> delete(
            @Parameter(description = "DTO que contiene el identificador del género que se desea eliminar")
            @RequestBody GeneroDto dto) {

        generoService.eliminarGenero(dto.getIdGenero());

        return ResponseEntity.ok("Género eliminado correctamente");
    }
}

