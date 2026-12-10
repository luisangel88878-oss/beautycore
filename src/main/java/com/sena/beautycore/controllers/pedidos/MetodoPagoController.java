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

import com.sena.beautycore.dtos.pedidos.MetodoPagoDto;
import com.sena.beautycore.service.pedidos.MetodoPagoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/metodos-pago")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")

public class MetodoPagoController {

    private final MetodoPagoService metodoPagoService;

    // 1. Crear metodo de pago: POST http://localhost:8080/api/metodos-pago
    @PostMapping
    public ResponseEntity<MetodoPagoDto> crear(@Valid @RequestBody MetodoPagoDto dto) {
        return new ResponseEntity<>(metodoPagoService.crearMetodoPago(dto), HttpStatus.CREATED);
    }

    // 2. Listar todos: GET http://localhost:8080/api/metodos-pago
    @GetMapping
    public ResponseEntity<List<MetodoPagoDto>> listar() {
        return ResponseEntity.ok(metodoPagoService.listarMetodosPago());
    }

    // 3. Buscar por ID: GET http://localhost:8080/api/metodos-pago/1
    @GetMapping("/{id}")
    public ResponseEntity<MetodoPagoDto> obtenerPorId(@PathVariable Byte id) {
        return ResponseEntity.ok(metodoPagoService.obtenerPorId(id));
    }

    // 4. Actualizar metodo de pago: PUT http://localhost:8080/api/metodos-pago/1
    @PutMapping("/{id}")
    public ResponseEntity<MetodoPagoDto> actualizar(@PathVariable Byte id, @Valid @RequestBody MetodoPagoDto dto) {
        return ResponseEntity.ok(metodoPagoService.actualizarMetodoPago(id, dto));
    }

    // 5. Eliminar metodo de pago: DELETE http://localhost:8080/api/metodos-pago/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Byte id) {
        metodoPagoService.eliminarMetodoPago(id);
        return ResponseEntity.noContent().build();
    }

}
