package com.sena.beautycore.controllers.devoluciones;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.beautycore.dtos.devoluciones.DevolucionesDto;
import com.sena.beautycore.service.devoluciones.DevolucionesService;

// Documentación Swagger - OpenAPI
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/devoluciones")

@Tag(
    name = "Devoluciones",
    description = "Operaciones para la gestión de devoluciones y reembolsos del sistema Sky Heart"
)
public class DevolucionesController {

    private final DevolucionesService devolucionService;

    public DevolucionesController(DevolucionesService devolucionService) {
        this.devolucionService = devolucionService;
    }

    // ==================================================
    // 1. LISTAR TODAS LAS DEVOLUCIONES
    // ==================================================

    @Operation(
        summary = "Listar todas las devoluciones",
        description = """
                Retorna una lista con todas las devoluciones
                registradas en el sistema Sky Heart.

                Si no existen devoluciones registradas,
                retorna una colección vacía.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Consulta realizada correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = DevolucionesDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping
    public ResponseEntity<List<DevolucionesDto>> listarTodas() {
        return ResponseEntity.ok(devolucionService.listarTodas());
    }

    // ==================================================
    // 2. BUSCAR DEVOLUCIÓN POR ID
    // ==================================================

    @Operation(
        summary = "Consultar devolución por ID",
        description = """
                Permite consultar una devolución mediante
                su identificador único.

                El identificador se recibe dentro del
                cuerpo de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Devolución encontrada correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = DevolucionesDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Devolución no encontrada"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/buscar")
    public ResponseEntity<DevolucionesDto> buscarPorId(
            @Parameter(description = "Objeto que contiene el identificador de la devolución")
            @RequestBody DevolucionesDto dto) {

        return ResponseEntity.ok(
                devolucionService.buscarPorId(dto.getIdDevoluciones()));
    }

    // ==================================================
    // 3. CREAR DEVOLUCIÓN
    // ==================================================

    @Operation(
        summary = "Registrar una devolución",
        description = """
                Permite registrar una nueva devolución
                en el sistema Sky Heart.

                Recibe la información de la devolución
                mediante el cuerpo de la solicitud.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Devolución registrada correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = DevolucionesDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Pedido o recurso relacionado no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping
    public ResponseEntity<DevolucionesDto> crear(
            @RequestBody DevolucionesDto dto) {

        DevolucionesDto creada = devolucionService.crear(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    // ==================================================
    // 4. ACTUALIZAR DEVOLUCIÓN
    // ==================================================

    @Operation(
        summary = "Actualizar devolución",
        description = """
                Permite actualizar la información de una
                devolución previamente registrada.

                El identificador y los nuevos datos
                se reciben en el cuerpo de la solicitud.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Devolución actualizada correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = DevolucionesDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Devolución no encontrada"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PutMapping("/actualizar")
    public ResponseEntity<DevolucionesDto> actualizar(
            @Parameter(description = "Objeto con el identificador y los datos de la devolución")
            @RequestBody DevolucionesDto dto) {

        return ResponseEntity.ok(
                devolucionService.actualizar(dto.getIdDevoluciones(), dto));
    }

    // ==================================================
    // 5. AUTORIZAR REEMBOLSO
    // ==================================================

    @Operation(
        summary = "Autorizar reembolso",
        description = """
                Permite autorizar el reembolso asociado
                a una devolución registrada en el sistema.

                Recibe el identificador de la devolución
                para realizar la operación correspondiente.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Reembolso autorizado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = DevolucionesDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Solicitud inválida"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Devolución no encontrada"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PatchMapping("/autorizar-reembolso")
    public ResponseEntity<DevolucionesDto> autorizarReembolso(
            @Parameter(description = "Objeto que contiene el identificador de la devolución")
            @RequestBody DevolucionesDto dto) {

        return ResponseEntity.ok(
                devolucionService.autorizarReembolso(dto.getIdDevoluciones()));
    }

    // ==================================================
    // 6. VALIDAR MOTIVO DE DEVOLUCIÓN
    // ==================================================

    @Operation(
        summary = "Validar motivo de devolución",
        description = """
                Permite validar el motivo asociado
                a una devolución mediante su identificador.

                Retorna un valor booleano que indica
                el resultado de la validación.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Validación realizada correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(
                    type = "boolean",
                    example = "true"
                )
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Devolución no encontrada"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/validar-motivo")
    public ResponseEntity<Boolean> validarMotivo(
            @Parameter(description = "Objeto que contiene el identificador de la devolución")
            @RequestBody DevolucionesDto dto) {

        return ResponseEntity.ok(
                devolucionService.validarMotivo(dto.getIdDevoluciones()));
    }

    // ==================================================
    // 7. ELIMINAR DEVOLUCIÓN
    // ==================================================

    @Operation(
        summary = "Eliminar devolución",
        description = """
                Permite eliminar una devolución del sistema
                mediante su identificador único.

                Si la operación se realiza correctamente,
                retorna una respuesta sin contenido.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "204",
            description = "Devolución eliminada correctamente"
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Devolución no encontrada"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @DeleteMapping("/eliminar")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "Objeto que contiene el identificador de la devolución")
            @RequestBody DevolucionesDto dto) {

        devolucionService.eliminar(dto.getIdDevoluciones());

        return ResponseEntity.noContent().build();
    }
}
