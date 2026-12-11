package com.sena.beautycore.controllers.catalogo;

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

import com.sena.beautycore.dtos.catalogo.ProductoDto;
import com.sena.beautycore.service.catalogo.ProductoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

// Documentación Swagger - OpenAPI
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor

@Tag(
    name = "Productos",
    description = "Operaciones para la gestión de productos del sistema Sky Heart"
)
public class ProductoController {

    private final ProductoService productoService;

    // ==================================================
    // 1. REGISTRAR NUEVO PRODUCTO
    // ==================================================

    @Operation(
        summary = "Registrar un nuevo producto",
        description = """
                Permite registrar un nuevo producto
                en el sistema Sky Heart.

                Recibe la información del producto mediante
                el cuerpo de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Producto registrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ProductoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Categoría o recurso relacionado no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping
    public ResponseEntity<ProductoDto> guardar(
            @Valid @RequestBody ProductoDto productoDto) {

        ProductoDto productoGuardado = productoService.guardar(productoDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(productoGuardado);
    }

    // ==================================================
    // 2. LISTAR TODOS LOS PRODUCTOS
    // ==================================================

    @Operation(
        summary = "Listar todos los productos",
        description = """
                Retorna una lista con todos los productos
                registrados en el sistema Sky Heart.

                Si no existen productos registrados,
                retorna una colección vacía.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Consulta realizada correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ProductoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping
    public ResponseEntity<List<ProductoDto>> listarTodos() {
        return ResponseEntity.ok(productoService.listarProductos());
    }

    // ==================================================
    // 3. CONSULTAR PRODUCTO POR ID
    // ==================================================

    @Operation(
        summary = "Consultar producto por ID",
        description = """
                Permite consultar un producto mediante
                su identificador único.

                El identificador del producto se recibe
                dentro del cuerpo de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Producto encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ProductoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Producto no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/buscar")
    public ResponseEntity<ProductoDto> consultaIdPost(
            @Parameter(description = "Objeto que contiene el identificador del producto")
            @RequestBody ProductoDto dto) {

        ProductoDto encontrado =
                productoService.buscarPorId(dto.getProducto());

        return ResponseEntity.ok(encontrado);
    }

    // ==================================================
    // 4. ACTUALIZAR PRODUCTO
    // ==================================================

    @Operation(
        summary = "Actualizar producto",
        description = """
                Permite actualizar la información de un
                producto previamente registrado.

                El identificador y los nuevos datos
                del producto se reciben en el cuerpo
                de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Producto actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ProductoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Producto no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PutMapping("/actualizar")
    public ResponseEntity<ProductoDto> actualizar(
            @Valid @RequestBody ProductoDto dto) {

        ProductoDto productoActualizado =
                productoService.actualizarProducto(dto.getProducto(), dto);

        return ResponseEntity.ok(productoActualizado);
    }

    // ==================================================
    // 5. ELIMINAR PRODUCTO
    // ==================================================

    @Operation(
        summary = "Eliminar producto",
        description = """
                Permite eliminar un producto del sistema
                mediante su identificador único.

                El identificador del producto se recibe
                dentro del cuerpo de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Producto eliminado correctamente"
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Producto no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @DeleteMapping("/eliminar")
    public ResponseEntity<String> delete(
            @Parameter(description = "Objeto que contiene el identificador del producto")
            @RequestBody ProductoDto dto) {

        productoService.eliminarProducto(dto.getProducto());

        return ResponseEntity.ok("Producto eliminado correctamente");
    }
}
