package com.sena.beautycore.controllers;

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

import com.sena.beautycore.dtos.ClienteDto;
import com.sena.beautycore.service.ClienteService;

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
@RequestMapping("/api/clientes")
@RequiredArgsConstructor

@Tag(
    name = "Clientes",
    description = "Operaciones para registrar, consultar, actualizar y eliminar clientes del sistema"
)
public class ClienteController {

    private final ClienteService clienteService;

    // ==================================================
    // 1. REGISTRAR NUEVO CLIENTE
    // ==================================================

    @Operation(
        summary = "Registrar un nuevo cliente",
        description = """
                Permite registrar un nuevo cliente en el sistema.
                Recibe los datos del cliente mediante el cuerpo
                de la solicitud y valida la información enviada.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Cliente registrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ClienteDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos del cliente inválidos"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping
    public ResponseEntity<ClienteDto> guardar(
            @Parameter(description = "Datos del cliente que se desea registrar")
            @Valid @RequestBody ClienteDto clienteDto) {

        ClienteDto clienteGuardado = clienteService.guardar(clienteDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(clienteGuardado);
    }

    // ==================================================
    // 2. LISTAR TODOS LOS CLIENTES
    // ==================================================

    @Operation(
        summary = "Listar todos los clientes",
        description = """
                Retorna una lista con todos los clientes
                registrados en el sistema.
                Si no existen clientes, retorna una lista vacía.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Lista de clientes consultada correctamente",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(
                    schema = @Schema(implementation = ClienteDto.class)
                )
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping
    public ResponseEntity<List<ClienteDto>> listarTodos() {
        return ResponseEntity.ok(clienteService.listarTodos());
    }

    // ==================================================
    // 3. CONSULTAR CLIENTE POR ID
    // ==================================================

    @Operation(
        summary = "Consultar cliente por ID",
        description = """
                Permite buscar un cliente mediante su
                identificador único.
                El identificador se envía dentro del cuerpo
                de la solicitud en el atributo id.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Cliente encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ClienteDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador del cliente inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Cliente no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/buscar")
    public ResponseEntity<ClienteDto> consultaIdPost(
            @Parameter(description = "DTO que contiene el identificador del cliente que se desea consultar")
            @RequestBody ClienteDto dto) {

        ClienteDto encontrado = clienteService.buscarPorId(dto.getId());

        return ResponseEntity.ok(encontrado);
    }

    // ==================================================
    // 4. ACTUALIZAR CLIENTE
    // ==================================================

    @Operation(
        summary = "Actualizar un cliente",
        description = """
                Permite modificar la información de un cliente
                existente mediante su identificador.
                Recibe los nuevos datos del cliente en el cuerpo
                de la solicitud.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Cliente actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ClienteDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos del cliente inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Cliente no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PutMapping("/actualizar")
    public ResponseEntity<ClienteDto> actualizar(
            @Parameter(description = "Datos del cliente que se desea actualizar")
            @Valid @RequestBody ClienteDto dto) {

        ClienteDto clienteActualizado =
                clienteService.actualizar(dto.getId(), dto);

        return ResponseEntity.ok(clienteActualizado);
    }

    // ==================================================
    // 5. ELIMINAR CLIENTE
    // ==================================================

    @Operation(
        summary = "Eliminar un cliente",
        description = """
                Permite eliminar un cliente registrado
                mediante su identificador único.
                El identificador se envía dentro del cuerpo
                de la solicitud en el atributo id.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Cliente eliminado correctamente",
            content = @Content(
                mediaType = "text/plain",
                schema = @Schema(
                    type = "string",
                    example = "Cliente eliminado correctamente"
                )
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador del cliente inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Cliente no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @DeleteMapping("/eliminar")
    public ResponseEntity<String> delete(
            @Parameter(description = "DTO que contiene el identificador del cliente que se desea eliminar")
            @RequestBody ClienteDto dto) {

        clienteService.eliminar(dto.getId());

        return ResponseEntity.ok("Cliente eliminado correctamente");
    }
}
