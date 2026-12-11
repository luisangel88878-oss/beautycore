package com.sena.beautycore.controllers.devoluciones;


import jakarta.validation.Valid;
import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.beautycore.dtos.devoluciones.EstadoReembolsoDto;
import com.sena.beautycore.service.devoluciones.EstadoReembolsoService;

// Documentación Swagger - OpenAPI
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/estados-reembolso")
@RequiredArgsConstructor

@Tag(
    name = "Estados de reembolso",
    description = "Operaciones para la gestión de los estados de reembolso en el sistema Sky Heart"
)
public class EstadoReembolsoController {

    private final EstadoReembolsoService estadoReembolsoService;

    // ==================================================
    // 1. REGISTRAR NUEVO ESTADO DE REEMBOLSO
    // ==================================================

    @Operation(
        summary = "Registrar un nuevo estado de reembolso",
        description = """
                Permite registrar un nuevo estado de reembolso
                en el sistema Sky Heart.

                Recibe la información del estado mediante
                el cuerpo de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Estado de reembolso registrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = EstadoReembolsoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping
    public ResponseEntity<EstadoReembolsoDto> guardar(
            @Valid @RequestBody EstadoReembolsoDto estadoReembolsoDto) {

        EstadoReembolsoDto estadoGuardado =
                estadoReembolsoService.guardar(estadoReembolsoDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(estadoGuardado);
    }

    // ==================================================
    // 2. LISTAR TODOS LOS ESTADOS DE REEMBOLSO
    // ==================================================

    @Operation(
        summary = "Listar todos los estados de reembolso",
        description = """
                Retorna una lista con todos los estados
                de reembolso registrados en el sistema.

                Si no existen estados registrados,
                retorna una colección vacía.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Consulta realizada correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = EstadoReembolsoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping
    public ResponseEntity<List<EstadoReembolsoDto>> listarTodos() {
        return ResponseEntity.ok(estadoReembolsoService.listarTodos());
    }

    // ==================================================
    // 3. CONSULTAR ESTADO DE REEMBOLSO POR ID
    // ==================================================

    @Operation(
        summary = "Consultar estado de reembolso por ID",
        description = """
                Permite consultar un estado de reembolso
                mediante su identificador único.

                El identificador se recibe dentro del
                cuerpo de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Estado de reembolso encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = EstadoReembolsoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Estado de reembolso no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/buscar")
    public ResponseEntity<EstadoReembolsoDto> consultaIdPost(
            @Parameter(description = "Objeto que contiene el identificador del estado de reembolso")
            @RequestBody EstadoReembolsoDto dto) {

        EstadoReembolsoDto encontrado =
                estadoReembolsoService.buscarPorId(dto.getIdEstadoReembolso());

        return ResponseEntity.ok(encontrado);
    }
}

