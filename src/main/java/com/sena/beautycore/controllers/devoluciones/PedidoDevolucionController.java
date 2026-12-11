package com.sena.beautycore.controllers.devoluciones;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sena.beautycore.dtos.devoluciones.PedidoDevolucionDtoo;
import com.sena.beautycore.service.devoluciones.PedidoDevolucionService;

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
@RequestMapping("/api/pedido-devoluciones")

@Tag(
    name = "Devoluciones de pedidos",
    description = "Operaciones para la gestión de las devoluciones de pedidos en el sistema Sky Heart"
)
public class PedidoDevolucionController {

    private final PedidoDevolucionService pedidoDevolucionService;

    public PedidoDevolucionController(PedidoDevolucionService pedidoDevolucionService) {
        this.pedidoDevolucionService = pedidoDevolucionService;
    }

    // ==================================================
    // 1. LISTAR TODAS LAS DEVOLUCIONES DE PEDIDOS
    // ==================================================

    @Operation(
        summary = "Listar todas las devoluciones de pedidos",
        description = """
                Retorna una lista con todas las devoluciones
                de pedidos registradas en el sistema.
                Si no existen registros, retorna una lista vacía.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Lista de devoluciones consultada correctamente",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(
                    schema = @Schema(implementation = PedidoDevolucionDtoo.class)
                )
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping
    public ResponseEntity<List<PedidoDevolucionDtoo>> listarTodos() {
        return ResponseEntity.ok(pedidoDevolucionService.listarTodos());
    }

    // ==================================================
    // 2. BUSCAR DEVOLUCIÓN POR ID
    // ==================================================

    @Operation(
        summary = "Buscar devolución de pedido por ID",
        description = """
                Permite consultar una devolución de pedido
                mediante su identificador único.
                El identificador se recibe en el cuerpo
                de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Devolución encontrada correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = PedidoDevolucionDtoo.class)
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
    public ResponseEntity<PedidoDevolucionDtoo> buscarPorId(
            @Parameter(description = "Objeto que contiene el identificador de la devolución")
            @RequestBody PedidoDevolucionDtoo dto) {

        return ResponseEntity.ok(
                pedidoDevolucionService.buscarPorId(dto.getIdPedidoDevolucion())
        );
    }

    // ==================================================
    // 3. CREAR UNA DEVOLUCIÓN
    // ==================================================

    @Operation(
        summary = "Crear una devolución de pedido",
        description = """
                Permite registrar una nueva devolución de pedido
                en el sistema Sky Heart.
                Recibe la información de la devolución
                mediante el cuerpo de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Devolución creada correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = PedidoDevolucionDtoo.class)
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
    public ResponseEntity<PedidoDevolucionDtoo> crear(
            @RequestBody PedidoDevolucionDtoo dto) {

        PedidoDevolucionDtoo creada = pedidoDevolucionService.guardar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(creada);
    }

    // ==================================================
    // 4. ACTUALIZAR UNA DEVOLUCIÓN
    // ==================================================

    @Operation(
        summary = "Actualizar una devolución de pedido",
        description = """
                Permite modificar la información de una devolución
                existente mediante su identificador único.
                Recibe los nuevos datos en el cuerpo
                de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Devolución actualizada correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = PedidoDevolucionDtoo.class)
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
    public ResponseEntity<PedidoDevolucionDtoo> actualizar(
            @Parameter(description = "Objeto con el identificador y los datos actualizados de la devolución")
            @RequestBody PedidoDevolucionDtoo dto) {

        return ResponseEntity.ok(
                pedidoDevolucionService.actualizar(dto.getIdPedidoDevolucion(), dto)
        );
    }

    // ==================================================
    // 5. PROCESAR UNA DEVOLUCIÓN
    // ==================================================

    @Operation(
        summary = "Procesar una devolución de pedido",
        description = """
                Permite procesar una devolución de pedido
                mediante su identificador único.
                El servicio realiza el procesamiento
                correspondiente a la devolución.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Devolución procesada correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = PedidoDevolucionDtoo.class)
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
    @PatchMapping("/procesar")
    public ResponseEntity<PedidoDevolucionDtoo> procesarDevolucion(
            @Parameter(description = "Objeto que contiene el identificador de la devolución que se va a procesar")
            @RequestBody PedidoDevolucionDtoo dto) {

        return ResponseEntity.ok(
                pedidoDevolucionService.procesarDevolucion(dto.getIdPedidoDevolucion())
        );
    }

    // ==================================================
    // 6. ELIMINAR UNA DEVOLUCIÓN
    // ==================================================

    @Operation(
        summary = "Eliminar una devolución de pedido",
        description = """
                Permite eliminar una devolución de pedido
                mediante su identificador único.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "204",
            description = "Devolución eliminada correctamente. No retorna contenido."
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
            @Parameter(description = "Objeto que contiene el identificador de la devolución que se va a eliminar")
            @RequestBody PedidoDevolucionDtoo dto) {

        pedidoDevolucionService.eliminar(dto.getIdPedidoDevolucion());

        return ResponseEntity.noContent().build();
    }
}
