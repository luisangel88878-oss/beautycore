package com.sena.beautycore.controllers.pedidos;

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

import com.sena.beautycore.dtos.pedidos.EstadoPedidoDto;
import com.sena.beautycore.service.pedidos.EstadoPedidoService;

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
@RequestMapping("/api/estados-pedido")
@RequiredArgsConstructor

@Tag(
    name = "Estados de pedido",
    description = "Operaciones para la gestión de los estados de los pedidos en el sistema Sky Heart"
)
public class EstadoPedidoController {

    private final EstadoPedidoService estadoPedidoService;

    // ==================================================
    // 1. REGISTRAR NUEVO ESTADO DE PEDIDO
    // ==================================================

    @Operation(
        summary = "Registrar un nuevo estado de pedido",
        description = """
                Permite registrar un nuevo estado de pedido
                en el sistema Sky Heart.
                Recibe la información mediante el cuerpo
                de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Estado de pedido registrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = EstadoPedidoDto.class)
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
    public ResponseEntity<EstadoPedidoDto> guardar(
            @Valid @RequestBody EstadoPedidoDto estadoPedidoDto) {

        EstadoPedidoDto guardado = estadoPedidoService.guardar(estadoPedidoDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(guardado);
    }

    // ==================================================
    // 2. LISTAR TODOS LOS ESTADOS DE PEDIDO
    // ==================================================

    @Operation(
        summary = "Listar todos los estados de pedido",
        description = """
                Retorna una lista con todos los estados
                de pedido registrados en el sistema.
                Si no existen registros, retorna una lista vacía.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Lista de estados de pedido consultada correctamente",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(
                    schema = @Schema(implementation = EstadoPedidoDto.class)
                )
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping
    public ResponseEntity<List<EstadoPedidoDto>> listarTodos() {
        return ResponseEntity.ok(estadoPedidoService.listarTodos());
    }

    // ==================================================
    // 3. CONSULTAR ESTADO DE PEDIDO POR ID
    // ==================================================

    @Operation(
        summary = "Consultar estado de pedido por ID",
        description = """
                Permite consultar un estado de pedido
                mediante su identificador único.
                El identificador se recibe en el cuerpo
                de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Estado de pedido encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = EstadoPedidoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Estado de pedido no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/buscar")
    public ResponseEntity<EstadoPedidoDto> consultaIdPost(
            @Parameter(description = "Objeto que contiene el identificador del estado de pedido")
            @RequestBody EstadoPedidoDto dto) {

        EstadoPedidoDto encontrado =
                estadoPedidoService.buscarPorId(dto.getId());

        return ResponseEntity.ok(encontrado);
    }

    // ==================================================
    // 4. ACTUALIZAR ESTADO DE PEDIDO
    // ==================================================

    @Operation(
        summary = "Actualizar estado de pedido",
        description = """
                Permite modificar la información de un estado
                de pedido existente mediante su identificador.
                Recibe los nuevos datos en el cuerpo
                de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Estado de pedido actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = EstadoPedidoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Estado de pedido no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PutMapping("/actualizar")
    public ResponseEntity<EstadoPedidoDto> actualizar(
            @Valid @RequestBody EstadoPedidoDto dto) {

        EstadoPedidoDto actualizado =
                estadoPedidoService.actualizar(dto.getId(), dto);

        return ResponseEntity.ok(actualizado);
    }

    // ==================================================
    // 5. ELIMINAR ESTADO DE PEDIDO
    // ==================================================

    @Operation(
        summary = "Eliminar estado de pedido",
        description = """
                Permite eliminar un estado de pedido
                mediante su identificador único.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Estado de pedido eliminado correctamente",
            content = @Content(
                mediaType = "text/plain",
                schema = @Schema(
                    type = "string",
                    example = "Estado de pedido eliminado correctamente"
                )
            )
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Estado de pedido no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @DeleteMapping("/eliminar")
    public ResponseEntity<String> delete(
            @Parameter(description = "Objeto que contiene el identificador del estado de pedido")
            @RequestBody EstadoPedidoDto dto) {

        estadoPedidoService.eliminar(dto.getId());

        return ResponseEntity.ok("Estado de pedido eliminado correctamente");
    }
}
