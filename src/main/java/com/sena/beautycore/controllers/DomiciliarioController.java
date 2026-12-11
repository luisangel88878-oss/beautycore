package com.sena.beautycore.controllers;


import jakarta.validation.Valid;
import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.beautycore.dtos.DomiciliarioDto;
import com.sena.beautycore.dtos.DomiciliarioDtoResponse;
import com.sena.beautycore.service.DomiciliariosService;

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
@RequestMapping("/api/domiciliarios")
@RequiredArgsConstructor

@Tag(
    name = "Domiciliarios",
    description = "Operaciones para registrar, consultar, actualizar y eliminar domiciliarios del sistema"
)
public class DomiciliarioController {

    private final DomiciliariosService domiciliarioService;

    // ==================================================
    // 1. REGISTRAR NUEVO DOMICILIARIO
    // ==================================================

    @Operation(
        summary = "Registrar un nuevo domiciliario",
        description = """
                Permite registrar un nuevo domiciliario en el sistema.
                Recibe los datos mediante DomiciliarioDto y retorna
                la información del domiciliario registrado mediante
                DomiciliarioDtoResponse.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Domiciliario registrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = DomiciliarioDtoResponse.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos del domiciliario inválidos"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping
    public ResponseEntity<DomiciliarioDtoResponse> guardar(
            @Parameter(description = "Datos del domiciliario que se desea registrar")
            @Valid @RequestBody DomiciliarioDto domiciliarioDto) {

        DomiciliarioDtoResponse domiciliarioGuardado =
                domiciliarioService.guardar(domiciliarioDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(domiciliarioGuardado);
    }

    // ==================================================
    // 2. LISTAR TODOS LOS DOMICILIARIOS
    // ==================================================

    @Operation(
        summary = "Listar todos los domiciliarios",
        description = """
                Retorna una lista con todos los domiciliarios
                registrados en el sistema.
                La información de cada domiciliario se presenta
                mediante DomiciliarioDtoResponse.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Lista de domiciliarios consultada correctamente",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(
                    schema = @Schema(implementation = DomiciliarioDtoResponse.class)
                )
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping
    public ResponseEntity<List<DomiciliarioDtoResponse>> listarTodos() {
        return ResponseEntity.ok(domiciliarioService.listarTodos());
    }

    // ==================================================
    // 3. CONSULTAR DOMICILIARIO POR ID
    // ==================================================

    @Operation(
        summary = "Consultar domiciliario por ID",
        description = """
                Permite buscar un domiciliario mediante su
                identificador único.
                El identificador se envía dentro del cuerpo
                de la solicitud en el atributo domiciliario.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Domiciliario encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = DomiciliarioDtoResponse.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador del domiciliario inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Domiciliario no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/buscar")
    public ResponseEntity<DomiciliarioDtoResponse> consultaIdPost(
            @Parameter(description = "DTO de respuesta que contiene el identificador del domiciliario que se desea consultar")
            @RequestBody DomiciliarioDtoResponse dto) {

        DomiciliarioDtoResponse encontrado =
                domiciliarioService.buscarPorId(dto.getDomiciliario());

        return ResponseEntity.ok(encontrado);
    }

    // ==================================================
    // 4. ACTUALIZAR DOMICILIARIO
    // ==================================================

    @Operation(
        summary = "Actualizar un domiciliario",
        description = """
                Permite modificar la información de un domiciliario
                existente mediante su identificador.
                Recibe los nuevos datos mediante DomiciliarioDto
                y retorna el resultado mediante DomiciliarioDtoResponse.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Domiciliario actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = DomiciliarioDtoResponse.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos del domiciliario inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Domiciliario no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PutMapping("/actualizar")
    public ResponseEntity<DomiciliarioDtoResponse> actualizar(
            @Parameter(description = "Datos del domiciliario que se desea actualizar")
            @Valid @RequestBody DomiciliarioDto dto) {

        DomiciliarioDtoResponse domiciliarioActualizado =
                domiciliarioService.actualizar(dto.getDomiciliario(), dto);

        return ResponseEntity.ok(domiciliarioActualizado);
    }

    // ==================================================
    // 5. ELIMINAR DOMICILIARIO
    // ==================================================

    @Operation(
        summary = "Eliminar un domiciliario",
        description = """
                Permite eliminar un domiciliario registrado
                mediante su identificador único.
                El identificador se envía dentro del cuerpo
                de la solicitud en el atributo domiciliario.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Domiciliario eliminado correctamente",
            content = @Content(
                mediaType = "text/plain",
                schema = @Schema(
                    type = "string",
                    example = "Domiciliario eliminado correctamente"
                )
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador del domiciliario inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Domiciliario no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @DeleteMapping("/eliminar")
    public ResponseEntity<String> delete(
            @Parameter(description = "DTO que contiene el identificador del domiciliario que se desea eliminar")
            @RequestBody DomiciliarioDtoResponse dto) {

        domiciliarioService.eliminar(dto.getDomiciliario());

        return ResponseEntity.ok("Domiciliario eliminado correctamente");
    }
}
