package com.sena.beautycore.controllers.pedidos;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.beautycore.dtos.pedidos.PedidoDto;
import com.sena.beautycore.service.pedidos.PedidoService;

import java.math.BigDecimal;
import java.util.List;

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
@RequestMapping("/api/pedidos")

@Tag(
    name = "Pedidos",
    description = "Operaciones para la gestión, consulta y procesamiento de pedidos en el sistema Sky Heart"
)
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // ==================================================
    // 1. LISTAR TODOS LOS PEDIDOS
    // ==================================================

    @Operation(
        summary = "Listar todos los pedidos",
        description = """
                Retorna una lista con todos los pedidos
                registrados en el sistema.
                Si no existen pedidos, retorna una lista vacía.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Lista de pedidos consultada correctamente",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(
                    schema = @Schema(implementation = PedidoDto.class)
                )
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping
    public ResponseEntity<List<PedidoDto>> listarTodos() {
        return ResponseEntity.ok(pedidoService.listarTodos());
    }

    // ==================================================
    // 2. BUSCAR PEDIDO POR ID
    // ==================================================

    @Operation(
        summary = "Buscar pedido por ID",
        description = """
                Permite consultar un pedido mediante
                su identificador único.
                El identificador se recibe en el cuerpo
                de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Pedido encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = PedidoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Pedido no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/buscar")
    public ResponseEntity<PedidoDto> buscarPorId(
            @Parameter(description = "Objeto que contiene el identificador del pedido")
            @RequestBody PedidoDto dto) {

        return ResponseEntity.ok(
                pedidoService.buscarPorId(dto.getPedido())
        );
    }

    // ==================================================
    // 3. CREAR UN PEDIDO
    // ==================================================

    @Operation(
        summary = "Crear un pedido",
        description = """
                Permite registrar un nuevo pedido
                en el sistema Sky Heart.
                Recibe la información del pedido
                mediante el cuerpo de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Pedido creado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = PedidoDto.class)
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
    public ResponseEntity<PedidoDto> crear(
            @Parameter(description = "Datos del pedido que se desea registrar")
            @RequestBody PedidoDto dto) {

        PedidoDto creado = pedidoService.guardar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(creado);
    }

    // ==================================================
    // 4. ACTUALIZAR UN PEDIDO
    // ==================================================

    @Operation(
        summary = "Actualizar un pedido",
        description = """
                Permite modificar la información de un pedido
                existente mediante su identificador único.
                Recibe los nuevos datos en el cuerpo
                de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Pedido actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = PedidoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Pedido no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PutMapping("/actualizar")
    public ResponseEntity<PedidoDto> actualizar(
            @Parameter(description = "Objeto con el identificador y los datos actualizados del pedido")
            @RequestBody PedidoDto dto) {

        return ResponseEntity.ok(
                pedidoService.actualizar(dto.getPedido(), dto)
        );
    }

    // ==================================================
    // 5. CALCULAR TOTAL DEL PEDIDO
    // ==================================================

    @Operation(
        summary = "Calcular total del pedido",
        description = """
                Permite calcular y actualizar el total
                de un pedido mediante su identificador.
                Recibe el identificador y el valor total
                en el cuerpo de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Total del pedido calculado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(
                    implementation = BigDecimal.class,
                    example = "250000.00"
                )
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Pedido no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PatchMapping("/total")
    public ResponseEntity<BigDecimal> calcularTotal(
            @Parameter(description = "Objeto que contiene el identificador y el total del pedido")
            @RequestBody PedidoDto dto) {

        return ResponseEntity.ok(
                pedidoService.calcularTotal(dto.getPedido(), dto.getTotal())
        );
    }

    // ==================================================
    // 6. CAMBIAR ESTADO DEL PEDIDO
    // ==================================================

    @Operation(
        summary = "Cambiar estado del pedido",
        description = """
                Permite modificar el estado de un pedido
                mediante su identificador.
                Recibe el identificador del pedido y
                el nuevo estado en el cuerpo de la solicitud.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Estado del pedido actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = PedidoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Pedido no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PatchMapping("/estado")
    public ResponseEntity<PedidoDto> cambiarEstado(
            @Parameter(description = "Objeto que contiene el identificador del pedido y el nuevo estado")
            @RequestBody PedidoDto dto) {

        return ResponseEntity.ok(
                pedidoService.cambiarEstado(dto.getPedido(), dto.getEstado())
        );
    }

    // ==================================================
    // 7. ELIMINAR UN PEDIDO
    // ==================================================

    @Operation(
        summary = "Eliminar un pedido",
        description = """
                Permite eliminar un pedido
                mediante su identificador único.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "204",
            description = "Pedido eliminado correctamente. No retorna contenido."
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Pedido no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @DeleteMapping("/eliminar")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "Objeto que contiene el identificador del pedido que se va a eliminar")
            @RequestBody PedidoDto dto) {

        pedidoService.eliminar(dto.getPedido());

        return ResponseEntity.noContent().build();
    }
}
