package com.sena.beautycore.controllers.pedidos;

import java.math.BigDecimal;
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

import com.sena.beautycore.dtos.pedidos.DetallePedidoDto;
import com.sena.beautycore.service.pedidos.DetallePedidoService;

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
@RequestMapping("/api/detalle-pedidos")

@Tag(
    name = "Detalles de pedidos",
    description = "Operaciones para la gestión y consulta de los detalles de los pedidos en Sky Heart"
)
public class DetallePedidoController {

    private final DetallePedidoService detallePedidoService;

    public DetallePedidoController(DetallePedidoService detallePedidoService) {
        this.detallePedidoService = detallePedidoService;
    }

    // ==================================================
    // 1. LISTAR TODOS LOS DETALLES DE PEDIDO
    // ==================================================

    @Operation(
        summary = "Listar todos los detalles de pedido",
        description = """
                Retorna una lista con todos los detalles de pedido
                registrados en el sistema.
                Si no existen registros, retorna una lista vacía.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Lista de detalles de pedido consultada correctamente",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(
                    schema = @Schema(implementation = DetallePedidoDto.class)
                )
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping
    public ResponseEntity<List<DetallePedidoDto>> listarTodos() {
        return ResponseEntity.ok(detallePedidoService.listarTodos());
    }

    // ==================================================
    // 2. BUSCAR DETALLE DE PEDIDO POR ID
    // ==================================================

    @Operation(
        summary = "Buscar detalle de pedido por ID",
        description = """
                Permite consultar un detalle de pedido
                mediante su identificador único.
                El identificador se recibe en el cuerpo
                de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Detalle de pedido encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = DetallePedidoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Detalle de pedido no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/buscar")
    public ResponseEntity<DetallePedidoDto> buscarPorId(
            @Parameter(description = "Objeto que contiene el identificador del detalle de pedido")
            @RequestBody DetallePedidoDto dto) {

        return ResponseEntity.ok(detallePedidoService.buscarPorId(dto.getIdDetallePedido()));
    }

    // ==================================================
    // 3. CREAR DETALLE DE PEDIDO
    // ==================================================

    @Operation(
        summary = "Crear detalle de pedido",
        description = """
                Permite registrar un nuevo detalle de pedido
                en el sistema Sky Heart.
                Recibe la información mediante el cuerpo
                de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Detalle de pedido creado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = DetallePedidoDto.class)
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
    public ResponseEntity<DetallePedidoDto> crear(
            @Parameter(description = "Datos del detalle de pedido que se desea registrar")
            @RequestBody DetallePedidoDto dto) {

        DetallePedidoDto creado = detallePedidoService.guardar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // ==================================================
    // 4. ACTUALIZAR DETALLE DE PEDIDO
    // ==================================================

    @Operation(
        summary = "Actualizar detalle de pedido",
        description = """
                Permite modificar la información de un detalle
                de pedido existente mediante su identificador.
                Recibe los nuevos datos en el cuerpo
                de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Detalle de pedido actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = DetallePedidoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Detalle de pedido no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PutMapping("/actualizar")
    public ResponseEntity<DetallePedidoDto> actualizar(
            @Parameter(description = "Objeto con el identificador y los datos actualizados del detalle de pedido")
            @RequestBody DetallePedidoDto dto) {

        return ResponseEntity.ok(
                detallePedidoService.actualizar(dto.getIdDetallePedido(), dto));
    }

    // ==================================================
    // 5. CALCULAR SUBTOTAL POR ID
    // ==================================================

    @Operation(
        summary = "Calcular subtotal de un detalle de pedido",
        description = """
                Calcula y retorna el subtotal correspondiente
                a un detalle de pedido específico, utilizando
                su identificador único.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Subtotal calculado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(
                    implementation = BigDecimal.class,
                    example = "150000.00"
                )
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Detalle de pedido no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/subtotal")
    public ResponseEntity<BigDecimal> calcularSubtotal(
            @Parameter(description = "Objeto que contiene el identificador del detalle de pedido")
            @RequestBody DetallePedidoDto dto) {

        return ResponseEntity.ok(
                detallePedidoService.calcularSubtotal(dto.getIdDetallePedido()));
    }

    // ==================================================
    // 6. CALCULAR TOTAL DE TODOS LOS DETALLES
    // ==================================================

    @Operation(
        summary = "Calcular total de todos los detalles",
        description = """
                Calcula y retorna el valor total correspondiente
                a todos los detalles de pedido registrados
                en el sistema.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Total de los detalles calculado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(
                    implementation = BigDecimal.class,
                    example = "450000.00"
                )
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping("/total")
    public ResponseEntity<BigDecimal> calcularTotalDetalles() {
        return ResponseEntity.ok(detallePedidoService.calcularTotalDetalles());
    }

    // ==================================================
    // 7. ELIMINAR DETALLE DE PEDIDO
    // ==================================================

    @Operation(
        summary = "Eliminar detalle de pedido",
        description = """
                Permite eliminar un detalle de pedido
                mediante su identificador único.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "204",
            description = "Detalle de pedido eliminado correctamente. No retorna contenido."
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Detalle de pedido no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @DeleteMapping("/eliminar")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "Objeto que contiene el identificador del detalle de pedido que se va a eliminar")
            @RequestBody DetallePedidoDto dto) {

        detallePedidoService.eliminar(dto.getIdDetallePedido());
        return ResponseEntity.noContent().build();
    }
}
