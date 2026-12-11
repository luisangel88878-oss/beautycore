package com.sena.beautycore.controllers.catalogo;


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

import com.sena.beautycore.dtos.catalogo.DetalleIngresoDto;
import com.sena.beautycore.service.catalogo.DetalleIngresoService;

// Documentación Swagger - OpenAPI
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/detalles-ingreso")
@RequiredArgsConstructor

@Tag(
    name = "Detalles de ingreso",
    description = "Operaciones para la gestión de los detalles de ingreso de mercancía en Sky Heart"
)
public class DetalleIngresoController {

    private final DetalleIngresoService detalleIngresoService;

    // ==================================================
    // 1. REGISTRAR NUEVO DETALLE DE INGRESO
    // ==================================================

    @Operation(
        summary = "Registrar detalle de ingreso",
        description = """
                Permite registrar un nuevo detalle de ingreso
                de mercancía en el sistema Sky Heart.

                Recibe la información del detalle mediante
                el cuerpo de la solicitud.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Detalle de ingreso registrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = DetalleIngresoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Ingreso o producto relacionado no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping
    public ResponseEntity<DetalleIngresoDto> guardar(
            @Valid @RequestBody DetalleIngresoDto detalleIngresoDto) {

        DetalleIngresoDto guardado = detalleIngresoService.guardar(detalleIngresoDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(guardado);
    }

    // ==================================================
    // 2. LISTAR TODOS LOS DETALLES DE INGRESO
    // ==================================================

    @Operation(
        summary = "Listar todos los detalles de ingreso",
        description = """
                Retorna una lista con todos los detalles
                de ingreso registrados en el sistema.

                Si no existen registros, retorna una
                colección vacía.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Consulta realizada correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = DetalleIngresoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping
    public ResponseEntity<List<DetalleIngresoDto>> listarTodos() {
        return ResponseEntity.ok(detalleIngresoService.listarTodos());
    }

    // ==================================================
    // 3. CONSULTAR DETALLE DE INGRESO POR ID
    // ==================================================

    @Operation(
        summary = "Consultar detalle de ingreso por ID",
        description = """
                Permite consultar un detalle de ingreso
                mediante su identificador.

                El identificador se recibe en el cuerpo
                de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Detalle de ingreso encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = DetalleIngresoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Detalle de ingreso no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/buscar")
    public ResponseEntity<DetalleIngresoDto> consultaIdPost(
            @Parameter(description = "Datos que contienen el identificador del detalle de ingreso")
            @RequestBody DetalleIngresoDto dto) {

        DetalleIngresoDto encontrado =
                detalleIngresoService.buscarPorId(dto.getId());

        return ResponseEntity.ok(encontrado);
    }

    // ==================================================
    // 4. ACTUALIZAR DETALLE DE INGRESO
    // ==================================================

    @Operation(
        summary = "Actualizar detalle de ingreso",
        description = """
                Permite actualizar la información de un
                detalle de ingreso previamente registrado.

                El identificador y los nuevos datos se
                reciben mediante el cuerpo de la solicitud.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Detalle de ingreso actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = DetalleIngresoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Detalle de ingreso no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PutMapping("/actualizar")
    public ResponseEntity<DetalleIngresoDto> actualizar(
            @Valid @RequestBody DetalleIngresoDto dto) {

        DetalleIngresoDto actualizado =
                detalleIngresoService.actualizar(dto.getId(), dto);

        return ResponseEntity.ok(actualizado);
    }

    // ==================================================
    // 5. ELIMINAR DETALLE DE INGRESO
    // ==================================================

    @Operation(
        summary = "Eliminar detalle de ingreso",
        description = """
                Permite eliminar un detalle de ingreso
                mediante su identificador.

                El identificador se recibe en el cuerpo
                de la solicitud.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Detalle de ingreso eliminado correctamente"
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Detalle de ingreso no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @DeleteMapping("/eliminar")
    public ResponseEntity<String> delete(
            @Parameter(description = "Datos que contienen el identificador del detalle de ingreso")
            @RequestBody DetalleIngresoDto dto) {

        detalleIngresoService.eliminar(dto.getId());

        return ResponseEntity.ok("Detalle de ingreso eliminado correctamente");
    }
}
