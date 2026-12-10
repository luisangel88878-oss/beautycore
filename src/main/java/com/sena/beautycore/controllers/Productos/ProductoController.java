package com.sena.beautycore.controllers.Productos;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sena.beautycore.dtos.Productos.ProductoDto;
import com.sena.beautycore.dtos.Productos.ProductoDtoResponse;
import com.sena.beautycore.service.productos.ProductoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

    @RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Permite peticiones desde el frontend (React)

public class ProductoController {



    private final ProductoService productoService;

    // 1. Crear un nuevo perfume: POST http://localhost:8080/api/productos
    @PostMapping
    public ResponseEntity<ProductoDtoResponse> crearProducto(@Valid @RequestBody ProductoDto productoDto) {
        ProductoDtoResponse nuevoProducto = productoService.crearProducto(productoDto);
        return new ResponseEntity<>(nuevoProducto, HttpStatus.CREATED);
    }

    // 2. Listar todos los perfumes: GET http://localhost:8080/api/productos
    @GetMapping
    public ResponseEntity<List<ProductoDtoResponse>> listarProductos() {
        return ResponseEntity.ok(productoService.listarProductos());
    }

    // 3. Consultar un perfume por ID: GET http://localhost:8080/api/productos/1
    @GetMapping("/{id}")
    public ResponseEntity<ProductoDtoResponse> obtenerPorId(@PathVariable Byte id) {
        return ResponseEntity.ok(productoService.obtenerPorId(id));
    }

    // 4. Actualizar datos de un perfume: PUT http://localhost:8080/api/productos/1
    @PutMapping("/{id}")
    public ResponseEntity<ProductoDtoResponse> actualizarProducto(
            @PathVariable Byte id,
            @Valid @RequestBody ProductoDto productoDto) {
        return ResponseEntity.ok(productoService.actualizarProducto(id, productoDto));
    }

    // 5. Eliminar un perfume: DELETE http://localhost:8080/api/productos/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Byte id) {
        productoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }

    // =========================================================================
    // GESTION DE INVENTARIO (AGREGAR Y QUITAR STOCK)
    // =========================================================================

    // 6. Sumar unidades al inventario: PATCH http://localhost:8080/api/productos/1/agregar-stock?cantidad=10
    @PatchMapping("/{id}/agregar-stock")
    public ResponseEntity<ProductoDtoResponse> agregarStock(
            @PathVariable Byte id,
            @RequestParam Integer cantidad) {
        return ResponseEntity.ok(productoService.agregarStock(id, cantidad));
    }

    // 7. Descontar unidades del inventario: PATCH http://localhost:8080/api/productos/1/quitar-stock?cantidad=2
    @PatchMapping("/{id}/quitar-stock")
    public ResponseEntity<ProductoDtoResponse> quitarStock(
            @PathVariable Byte id,
            @RequestParam Integer cantidad) {
        return ResponseEntity.ok(productoService.quitarStock(id, cantidad));
    }

    // =========================================================================
    // CONSULTAS PERSONALIZADAS DEL CATALOGO
    // =========================================================================

    // 8. Filtrar perfumes por categoria: GET http://localhost:8080/api/productos/categoria/1
    @GetMapping("/categoria/{idCategoria}")
    public ResponseEntity<List<ProductoDtoResponse>> listarPorCategoria(@PathVariable Byte idCategoria) {
        return ResponseEntity.ok(productoService.listarPorCategoria(idCategoria));
    }

    // 9. Filtrar por estado: GET http://localhost:8080/api/productos/estado?estado=Disponible
    @GetMapping("/estado")
    public ResponseEntity<List<ProductoDtoResponse>> listarPorEstado(@RequestParam String estado) {
        return ResponseEntity.ok(productoService.listarPorEstado(estado));
    }

    // 10. Filtrar por rango de precios: GET http://localhost:8080/api/productos/precio?min=50000&max=120000
    @GetMapping("/precio")
    public ResponseEntity<List<ProductoDtoResponse>> filtrarPorRangoDePrecio(
            @RequestParam Float min,
            @RequestParam Float max) {
        return ResponseEntity.ok(productoService.filtrarPorRangoDePrecio(min, max));
    }

    // 11. Listar solo los que tienen stock (> 0): GET http://localhost:8080/api/productos/disponibles
    @GetMapping("/disponibles")
    public ResponseEntity<List<ProductoDtoResponse>> listarConStockDisponible() {
        return ResponseEntity.ok(productoService.listarConStockDisponible());
    }

}

