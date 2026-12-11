package com.sena.beautycore.controllers.devoluciones;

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

import com.sena.beautycore.dtos.devoluciones.MetodoReembolsoDto;
import com.sena.beautycore.service.devoluciones.MetodoReembolsoService;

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
@RequestMapping("/api/metodos-reembolso")
@RequiredArgsConstructor

@Tag(
    name = "Métodos de reembolso",
    description = "Operaciones para la gestión de los métodos de reembolso en el sistema Sky Heart"
)
public class MetodoReembolsoController {

    private final MetodoReembolsoService metodoReembolsoService;

    // ==================================================
    // 1. REGISTRAR NUEVO MÉTODO DE REEMBOLSO
    // ==================================================

    @Operation(
        summary = "Registrar un nuevo método de reembolso",
        description = """
                Permite registrar un nuevo método de reembolso
                en el sistema Sky Heart.
                Recibe la información mediante el cuerpo
                de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Método de reembolso registrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = MetodoReembolsoDto.class)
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
    public ResponseEntity<MetodoReembolsoDto> guardar(
            @Valid @RequestBody MetodoReembolsoDto metodoReembolsoDto) {

        MetodoReembolsoDto metodoGuardado =
                metodoReembolsoService.guardar(metodoReembolsoDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(metodoGuardado);
    }

    // ==================================================
    // 2. LISTAR TODOS LOS MÉTODOS DE REEMBOLSO
    // ==================================================

    @Operation(
        summary = "Listar todos los métodos de reembolso",
        description = """
                Retorna una lista con todos los métodos
                de reembolso registrados en el sistema.
                Si no existen registros, retorna una lista vacía.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Lista de métodos de reembolso consultada correctamente",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(
                    schema = @Schema(implementation = MetodoReembolsoDto.class)
                )
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping
    public ResponseEntity<List<MetodoReembolsoDto>> listarTodos() {
        return ResponseEntity.ok(metodoReembolsoService.listarTodos());
    }

    // ==================================================
    // 3. CONSULTAR MÉTODO DE REEMBOLSO POR ID
    // ==================================================

    @Operation(
        summary = "Consultar método de reembolso por ID",
        description = """
                Permite consultar un método de reembolso
                mediante su identificador único.
                El identificador se recibe en el cuerpo
                de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Método de reembolso encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = MetodoReembolsoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Método de reembolso no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/buscar")
    public ResponseEntity<MetodoReembolsoDto> consultaIdPost(
            @Parameter(description = "Objeto que contiene el identificador del método de reembolso")
            @RequestBody MetodoReembolsoDto dto) {

        MetodoReembolsoDto encontrado =
                metodoReembolsoService.buscarPorId(dto.getIdMetodoReembolso());

        return ResponseEntity.ok(encontrado);
    }

    // ==================================================
    // 4. ACTUALIZAR MÉTODO DE REEMBOLSO
    // ==================================================

    @Operation(
        summary = "Actualizar método de reembolso",
        description = """
                Permite actualizar la información de un método
                de reembolso existente mediante su identificador.
                Recibe los nuevos datos en el cuerpo de la solicitud.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Método de reembolso actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = MetodoReembolsoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Método de reembolso no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PutMapping("/actualizar")
    public ResponseEntity<MetodoReembolsoDto> actualizar(
            @Valid @RequestBody MetodoReembolsoDto dto) {

        MetodoReembolsoDto metodoActualizado =
                metodoReembolsoService.actualizar(dto.getIdMetodoReembolso(), dto);

        return ResponseEntity.ok(metodoActualizado);
    }

    // ==================================================
    // 5. ELIMINAR MÉTODO DE REEMBOLSO
    // ==================================================

    @Operation(
        summary = "Eliminar método de reembolso",
        description = """
                Permite eliminar un método de reembolso
                mediante su identificador único.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Método de reembolso eliminado correctamente",
            content = @Content(
                mediaType = "text/plain",
                schema = @Schema(
                    type = "string",
                    example = "Método de reembolso eliminado correctamente"
                )
            )
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Método de reembolso no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @DeleteMapping("/eliminar")
    public ResponseEntity<String> delete(
            @Parameter(description = "Objeto que contiene el identificador del método de reembolso")
            @RequestBody MetodoReembolsoDto dto) {

        metodoReembolsoService.eliminar(dto.getIdMetodoReembolso());

        return ResponseEntity.ok("Método de reembolso eliminado correctamente");
    }
}
