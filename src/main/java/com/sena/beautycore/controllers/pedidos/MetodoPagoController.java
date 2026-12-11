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

import com.sena.beautycore.dtos.pedidos.MetodoPagoDto;
import com.sena.beautycore.service.pedidos.MetodoPagoService;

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
@RequestMapping("/api/metodos-pago")
@RequiredArgsConstructor

@Tag(
    name = "Métodos de pago",
    description = "Operaciones para la gestión de los métodos de pago en el sistema Sky Heart"
)
public class MetodoPagoController {

    private final MetodoPagoService metodoPagoService;

    // ==================================================
    // 1. REGISTRAR NUEVO MÉTODO DE PAGO
    // ==================================================

    @Operation(
        summary = "Registrar un nuevo método de pago",
        description = """
                Permite registrar un nuevo método de pago
                en el sistema Sky Heart.
                Recibe la información mediante el cuerpo
                de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Método de pago registrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = MetodoPagoDto.class)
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
    public ResponseEntity<MetodoPagoDto> guardar(
            @Valid @RequestBody MetodoPagoDto metodoPagoDto) {

        MetodoPagoDto guardado = metodoPagoService.guardar(metodoPagoDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(guardado);
    }

    // ==================================================
    // 2. LISTAR TODOS LOS MÉTODOS DE PAGO
    // ==================================================

    @Operation(
        summary = "Listar todos los métodos de pago",
        description = """
                Retorna una lista con todos los métodos
                de pago registrados en el sistema.
                Si no existen registros, retorna una lista vacía.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Lista de métodos de pago consultada correctamente",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(
                    schema = @Schema(implementation = MetodoPagoDto.class)
                )
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping
    public ResponseEntity<List<MetodoPagoDto>> listarTodos() {
        return ResponseEntity.ok(metodoPagoService.listarTodos());
    }

    // ==================================================
    // 3. CONSULTAR MÉTODO DE PAGO POR ID
    // ==================================================

    @Operation(
        summary = "Consultar método de pago por ID",
        description = """
                Permite consultar un método de pago
                mediante su identificador único.
                El identificador se recibe en el cuerpo
                de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Método de pago encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = MetodoPagoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Método de pago no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/buscar")
    public ResponseEntity<MetodoPagoDto> consultaIdPost(
            @Parameter(description = "Objeto que contiene el identificador del método de pago")
            @RequestBody MetodoPagoDto dto) {

        MetodoPagoDto encontrado =
                metodoPagoService.buscarPorId(dto.getId().intValue());

        return ResponseEntity.ok(encontrado);
    }

    // ==================================================
    // 4. ACTUALIZAR MÉTODO DE PAGO
    // ==================================================

    @Operation(
        summary = "Actualizar método de pago",
        description = """
                Permite modificar la información de un método
                de pago existente mediante su identificador.
                Recibe los nuevos datos en el cuerpo
                de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Método de pago actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = MetodoPagoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Método de pago no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PutMapping("/actualizar")
    public ResponseEntity<MetodoPagoDto> actualizar(
            @Valid @RequestBody MetodoPagoDto dto) {

        MetodoPagoDto actualizado =
                metodoPagoService.actualizar(dto.getId().intValue(), dto);

        return ResponseEntity.ok(actualizado);
    }

    // ==================================================
    // 5. ELIMINAR MÉTODO DE PAGO
    // ==================================================

    @Operation(
        summary = "Eliminar método de pago",
        description = """
                Permite eliminar un método de pago
                mediante su identificador único.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Método de pago eliminado correctamente",
            content = @Content(
                mediaType = "text/plain",
                schema = @Schema(
                    type = "string",
                    example = "Método de pago eliminado correctamente"
                )
            )
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Método de pago no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @DeleteMapping("/eliminar")
    public ResponseEntity<String> delete(
            @Parameter(description = "Objeto que contiene el identificador del método de pago")
            @RequestBody MetodoPagoDto dto) {

        metodoPagoService.eliminar(dto.getId().intValue());

        return ResponseEntity.ok("Método de pago eliminado correctamente");
    }
}
