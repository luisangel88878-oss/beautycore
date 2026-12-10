package com.sena.beautycore.controllers.Productos;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sena.beautycore.dtos.Productos.CategoriaDto;
import com.sena.beautycore.service.productos.CategoriaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

    @RestController
@RequestMapping (name = "api/categorias")
@RequiredArgsConstructor 
@CrossOrigin (origins = "*") // Permite peticiones desde el frontend (React)

public class CategoriaController {




    private final CategoriaService categoriaService;

    // 1. Crear una nueva categoria: POST http://localhost:8080/api/categorias
    @PostMapping
    public ResponseEntity<CategoriaDto> crearCategoria(@Valid @RequestBody CategoriaDto categoriaDto) {
        // Nota: Si en tu servicio lo dejaste como "guardar", cambia crearCategoria por guardar aqui
        CategoriaDto nuevaCategoria = categoriaService.guardar(categoriaDto);
        return new ResponseEntity<>(nuevaCategoria, HttpStatus.CREATED);
    }

    // 2. Listar todas las categorias: GET http://localhost:8080/api/categorias
    @GetMapping
    public ResponseEntity<List<CategoriaDto>> listarCategorias() {
        return ResponseEntity.ok(categoriaService.listarcategoria());
    }

    // 3. Obtener una categoria por su ID: GET http://localhost:8080/api/categorias/1
    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDto> obtenerPorId(@PathVariable Byte id) {
        return ResponseEntity.ok(categoriaService.obtenerPorId(id));
    }

    // 4. Actualizar una categoria existente: PUT http://localhost:8080/api/categorias/1
    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDto> actualizarCategoria(
            @PathVariable Byte id,
            @Valid @RequestBody CategoriaDto categoriaDto) {
        return ResponseEntity.ok(categoriaService.actualizarCategoria(id, categoriaDto));
    }

    // 5. Eliminar una categoria: DELETE http://localhost:8080/api/categorias/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCategoria(@PathVariable Byte id) {
        categoriaService.eliminarCategoria(id);
        return ResponseEntity.noContent().build();
    }

   

    // 6. Buscar por nombre exacto: GET http://localhost:8080/api/categorias/exacto?nombre=Perfumeria Femenina
    @GetMapping("/exacto")
    public ResponseEntity<CategoriaDto> obtenerPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(categoriaService.obtenerPorNombre(nombre));
    }

    // 7. Buscar por coincidencia parcial: GET http://localhost:8080/api/categorias/buscar?nombre=Per
    @GetMapping("/buscar")
    public ResponseEntity<List<CategoriaDto>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(categoriaService.buscarPorNombre(nombre));
    }


}

