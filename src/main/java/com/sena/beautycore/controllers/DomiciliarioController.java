package com.sena.beautycore.controllers;

import com.sena.beautycore.serviceImplement.DomiciliarioServiceImplement;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sena.beautycore.dtos.DomiciliarioDto;
import com.sena.beautycore.dtos.DomiciliarioDtoResponse;
import com.sena.beautycore.service.DomiciliariosService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping ("api/domiciliarios")
@RequiredArgsConstructor 


public class DomiciliarioController {

    private final DomiciliarioServiceImplement domiciliarioServiceImplement;
    private final DomiciliariosService domiser;

    // 1. Registrar un nuevo domiciliario
    @PostMapping("/crear")
    public ResponseEntity<DomiciliarioDtoResponse> guardar(@Valid @RequestBody DomiciliarioDto dto) {
        DomiciliarioDtoResponse domisave = domiser.guardar(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(domisave);
    }

    // 2. Listar todos los domiciliarios
    @GetMapping
    public ResponseEntity<List<DomiciliarioDtoResponse>> listarTodos() {
        return ResponseEntity.ok(domiser.listarTodos());
    }

    // 3. Consultar domiciliario por ID en la URL
    @GetMapping("/{id}")
    public ResponseEntity<DomiciliarioDtoResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(domiser.buscaDomId(id));
    }

    // 4. Consultar domiciliario por ID enviado en el body (oculto)
    @PostMapping("/buscar")
    public ResponseEntity<DomiciliarioDtoResponse> buscarPorIdPost(@RequestBody DomiciliarioDto dto) {
        return ResponseEntity.ok(domiser.buscaDomId(dto.getId()));
    }

    // 5. Consultar domiciliario por tipo y número de documento
    @GetMapping("/documento")
    public ResponseEntity<DomiciliarioDtoResponse> buscarPorDocumento(
            @RequestParam Byte tipoDocId,
            @RequestParam String numDoc) {
        return ResponseEntity.ok(domiser.buscarPorDocumento(tipoDocId, numDoc));
    }

    // 6. Actualizar domiciliario por ID
    @PutMapping("/{id}")
    public ResponseEntity<DomiciliarioDtoResponse> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody DomiciliarioDto dto) {
        DomiciliarioDtoResponse actualizado = domiser.actualizar(id, dto);
        return ResponseEntity.ok(actualizado);
    }

    // 7. Eliminar domiciliario por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        domiser.eliminar(id);
        return ResponseEntity.ok("Domiciliario con id: " + id + " eliminado correctamente");
    }

}
