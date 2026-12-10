package com.sena.beautycore.controllers.pedidos;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.beautycore.dtos.pedidos.EstadoPedidoDto;
import com.sena.beautycore.service.pedidos.EstadoPedidoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/estados-pedido")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")

public class EstadoPedidoController {

    private final EstadoPedidoService estadoPedidoService;

    // 1. Crear estado: POST http://localhost:8080/api/estados-pedido
    @PostMapping
    public ResponseEntity<EstadoPedidoDto> crear(@Valid @RequestBody EstadoPedidoDto dto) {
        return new ResponseEntity<>(estadoPedidoService.crearEstado(dto), HttpStatus.CREATED);
    }

    // 2. Listar todos: GET http://localhost:8080/api/estados-pedido
    @GetMapping
    public ResponseEntity<List<EstadoPedidoDto>> listar() {
        return ResponseEntity.ok(estadoPedidoService.listarEstados());
    }

    // 3. Buscar por ID: GET http://localhost:8080/api/estados-pedido/1
    @GetMapping("/{id}")
    public ResponseEntity<EstadoPedidoDto> obtenerPorId(@PathVariable Byte id) {
        return ResponseEntity.ok(estadoPedidoService.obtenerPorId(id));
    }

    // 4. Actualizar estado: PUT http://localhost:8080/api/estados-pedido/1
    @PutMapping("/{id}")
    public ResponseEntity<EstadoPedidoDto> actualizar(@PathVariable Byte id, @Valid @RequestBody EstadoPedidoDto dto) {
        return ResponseEntity.ok(estadoPedidoService.actualizarEstado(id, dto));
    }

    // 5. Eliminar estado: DELETE http://localhost:8080/api/estados-pedido/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Byte id) {
        estadoPedidoService.eliminarEstado(id);
        return ResponseEntity.noContent().build();
    }

}
