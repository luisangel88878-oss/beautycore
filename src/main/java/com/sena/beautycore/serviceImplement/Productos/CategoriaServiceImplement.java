package com.sena.beautycore.serviceImplement.Productos;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.beautycore.dtos.Productos.CategoriaDto;
import com.sena.beautycore.mappers.productos.CategoriaMapper;
import com.sena.beautycore.models.catalogo.Categoria;
import com.sena.beautycore.repositoryes.CategoriaRepository;
import com.sena.beautycore.service.productos.CategoriaService;

import jakarta.persistence.EntityNotFoundException;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class CategoriaServiceImplement implements CategoriaService {

    private final CategoriaRepository cateRepo;
    private final CategoriaMapper categoriaMapper;

    @Override
    @Transactional 
    public CategoriaDto guardar(CategoriaDto categoriaDto) {
        // Verifica que no exista otra categoria con el mismo nombre para evitar duplicados
        if (cateRepo.existsByNombCategoria(categoriaDto.getNombreCategoria())) {
            throw new IllegalArgumentException("Ya existe una categoria con el nombre: " + categoriaDto.getNombreCategoria());
        }

        // Convierte el DTO a entidad, la guarda en MySQL y devuelve el DTO con el ID generado
        Categoria categoria = categoriaMapper.toEntidad(categoriaDto);
        return categoriaMapper.toDto(cateRepo.save(categoria));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoriaDto> listarcategoria() {
        // Consulta todas las categorias y las transforma una a una a CategoriaDto
        return cateRepo.findAll()
                .stream()
                .map(categoriaMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CategoriaDto obtenerPorId(Byte id) {
        // Busca la categoria por su ID o lanza una excepcion si no existe
        Categoria categoria = cateRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Categoria no encontrada con ID: " + id));
        return categoriaMapper.toDto(categoria);
    }

    @Override
    @Transactional
    public CategoriaDto actualizarCategoria(Byte id, CategoriaDto categoriaDto) {
        // Busca la categoria existente en la base de datos
        Categoria categoria = cateRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Categoria no encontrada con ID: " + id));

        // Actualiza el nombre usando el metodo set tradicional y guarda los cambios
        categoria.setNombCategoria(categoriaDto.getNombreCategoria());
        return categoriaMapper.toDto(cateRepo.save(categoria));
    }

    @Override
    @Transactional
    public void eliminarCategoria(Byte id) {
        // Verifica que la categoria exista antes de intentar eliminarla
        if (!cateRepo.existsById(id)) {
            throw new EntityNotFoundException("Categoria no encontrada con ID: " + id);
        }
        cateRepo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public CategoriaDto obtenerPorNombre(String nombre) {
        // Busca una categoria por su nombre exacto sin distinguir mayusculas/minusculas
        Categoria categoria = cateRepo.findByNombCategoriaIgnoreCase(nombre)
                .orElseThrow(() -> new EntityNotFoundException("No se encontro la categoria:" + nombre));
                return categoriaMapper.toDto(categoria);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoriaDto> buscarPorNombre(String nombre) {
        // Busca categorias que contengan la palabra enviada (ej: "Femenina" o "Set")
        return cateRepo.findByNombCategoriaIgnoreCase(nombre)
                .stream()
                .map(categoriaMapper::toDto)
                .toList();
    }


    

}
