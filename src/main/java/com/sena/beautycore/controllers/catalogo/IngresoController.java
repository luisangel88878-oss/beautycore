package com.sena.beautycore.controllers.catalogo;

import jakarta.validation.Valid;
import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.sena.beautycore.dtos.catalogo.IngresoDto;
import com.sena.beautycore.service.catalogo.IngresosServices;

// Documentación Swagger - OpenAPI
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/ingresos")
@RequiredArgsConstructor

@Tag(
    name = "Ingresos",
    description = "Operaciones para la gestión de ingresos de mercancía en el sistema Sky Heart"
)
public class IngresoController {

    private final IngresosServices ingresoService;

    // ==================================================
    // 1. REGISTRAR UN NUEVO INGRESO
    // ==================================================

    @Operation(
        summary = "Registrar un nuevo ingreso",
        description = """
                Permite registrar un nuevo ingreso de
                mercancía en el sistema Sky Heart.

                Recibe la información del ingreso mediante
                el cuerpo de la solicitud.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Ingreso registrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = IngresoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Recurso relacionado no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public IngresoDto guardar(@Valid @RequestBody IngresoDto dto) {
        return ingresoService.guardar(dto);
    }

    // ==================================================
    // 2. LISTAR TODOS LOS INGRESOS
    // ==================================================

    @Operation(
        summary = "Listar todos los ingresos",
        description = """
                Retorna una lista con todos los ingresos
                de mercancía registrados en el sistema.

                Si no existen ingresos registrados,
                retorna una colección vacía.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Consulta realizada correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = IngresoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping
    public List<IngresoDto> listarTodos() {
        return ingresoService.listarTodos();
    }

    // ==================================================
    // 3. BUSCAR UN INGRESO POR SU NÚMERO
    // ==================================================

    @Operation(
        summary = "Consultar ingreso por número",
        description = """
                Permite consultar un ingreso mediante
                su número identificador.

                El número del ingreso se recibe en el
                cuerpo de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Ingreso encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = IngresoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Número de ingreso inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Ingreso no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/buscar")
    public IngresoDto buscarPorId(
            @Parameter(description = "Objeto que contiene el número del ingreso")
            @RequestBody IngresoDto dto) {

        return ingresoService.buscarPorId(dto.getNumero().intValue());
    }

    // ==================================================
    // 4. ACTUALIZAR UN INGRESO
    // ==================================================

    @Operation(
        summary = "Actualizar un ingreso",
        description = """
                Permite actualizar la información de un
                ingreso previamente registrado.

                El número identificador y los nuevos
                datos se reciben en el cuerpo de la solicitud.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Ingreso actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = IngresoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Ingreso no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PutMapping("/actualizar")
    public IngresoDto actualizar(@Valid @RequestBody IngresoDto dto) {
        return ingresoService.actualizar(dto.getNumero().intValue(), dto);
    }

    // ==================================================
    // 5. ELIMINAR UN INGRESO
    // ==================================================

    @Operation(
        summary = "Eliminar un ingreso",
        description = """
                Permite eliminar un ingreso registrado
                en el sistema mediante su número identificador.

                El número del ingreso se recibe en el
                cuerpo de la solicitud.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Ingreso eliminado correctamente"
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Número de ingreso inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Ingreso no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @DeleteMapping("/eliminar")
    public void eliminar(
            @Parameter(description = "Objeto que contiene el número del ingreso")
            @RequestBody IngresoDto dto) {

        ingresoService.eliminar(dto.getNumero().intValue());
    }
}

