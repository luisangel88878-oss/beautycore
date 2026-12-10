package com.sena.beautycore.controllers;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.sena.beautycore.dtos.UsuarioDto;
import com.sena.beautycore.dtos.UsuarioDtoResponse;
import com.sena.beautycore.service.UsuarioService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    // 1. Registrar un nuevo usuario
    @PostMapping
    public ResponseEntity<UsuarioDtoResponse> guardar(@Valid @RequestBody UsuarioDto usuarioDto) {
        UsuarioDtoResponse usuarioGuardado = usuarioService.guardar(usuarioDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(usuarioGuardado);
    }

    // 2. Listar todos los usuarios
    @GetMapping
    public ResponseEntity<List<UsuarioDtoResponse>> listarTodos() {
        return ResponseEntity.ok(usuarioService.listarTodos());
    }

    // 3. Consultar usuario por su ID
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDtoResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.buscarPorId(id));
    }

    // 4. Consultar usuario por ID enviado en el body
    @PostMapping("/buscar")
    public ResponseEntity<UsuarioDtoResponse> buscarPorIdPost(@RequestBody UsuarioDto usuarioDto) {
        UsuarioDtoResponse usuarioEncontrado = usuarioService.buscarPorId(usuarioDto.getId());
        return ResponseEntity.ok(usuarioEncontrado);
    }

    // 5. Actualizar usuario por ID en path
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDtoResponse> update(
            @PathVariable Long id,
            @RequestBody UsuarioDto usuarioDto) {
        UsuarioDtoResponse usuarioActualizado = usuarioService.actualizar(id, usuarioDto);
        return ResponseEntity.ok(usuarioActualizado);
    }

    // 6. Actualizar usuario enviando el ID en el body
    @PutMapping("/actualizar")
    public ResponseEntity<UsuarioDtoResponse> update2(@RequestBody UsuarioDto usuarioDto) {
        Long id = usuarioDto.getId();
        UsuarioDtoResponse usuarioActualizado = usuarioService.actualizar(id, usuarioDto);
        return ResponseEntity.ok(usuarioActualizado);
    }

    // 7. Eliminar usuario por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        usuarioService.eliminar(id);
        return ResponseEntity.ok("Usuario con id: " + id + " eliminado correctamente");
    }
}