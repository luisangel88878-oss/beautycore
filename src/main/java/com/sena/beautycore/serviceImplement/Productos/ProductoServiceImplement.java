package com.sena.beautycore.serviceImplement.Productos;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.beautycore.dtos.Productos.ProductoDto;
import com.sena.beautycore.dtos.Productos.ProductoDtoResponse;
import com.sena.beautycore.mappers.productos.ProductoMapper;
import com.sena.beautycore.models.catalogo.Categoria;
import com.sena.beautycore.models.catalogo.Producto;
import com.sena.beautycore.repositoryes.CategoriaRepository;
import com.sena.beautycore.repositoryes.ProductoRepository;
import com.sena.beautycore.service.productos.ProductoService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor 

public class ProductoServiceImplement implements ProductoService{

    private final ProductoRepository produRepo;
    private final CategoriaRepository categoriaRepository;
    private final ProductoMapper productoMapper;


    @Override
    @Transactional
    public ProductoDtoResponse crearProducto(ProductoDto productoDto) {
        // Busca la categoria usando el campo tipoCategoria (Byte) que llega en el DTO
        Categoria categoria = categoriaRepository.findById(productoDto.getTipoCategoria())
                .orElseThrow(() -> new EntityNotFoundException("Categoria no encontrada con ID: " + productoDto.getTipoCategoria()));

        // Convierte el DTO a entidad Producto y le asigna el objeto Categoria encontrado
        Producto producto = productoMapper.toEntidad(productoDto);
        producto.setCategoria(categoria);

        // Si no se envia estado o stock, asigna valores por defecto
        if (producto.getEstadoProducto() == null || producto.getEstadoProducto().isBlank()) {
            producto.setEstadoProducto("Disponible");
        }
        if (producto.getStock() == null) {
            producto.setStock(0);
        }

        // Guarda el producto en la base de datos y retorna el ProductoResponseDto
        return productoMapper.toDto(produRepo.save(producto));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoDtoResponse> listarProductos() {
        // Consulta todos los productos y los convierte a ProductoResponseDto
        return produRepo.findAll()
                .stream()
                .map(productoMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoDtoResponse obtenerPorId(Byte id) {
        // Busca el producto por su ID o lanza excepcion si no se encuentra
        Producto producto = produRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Producto no encontrado con ID: " + id));
        return productoMapper.toDto(producto);
    }

    @Override
    @Transactional
    public ProductoDtoResponse actualizarProducto(Byte id, ProductoDto productoDto) {
        // Verifica que el producto exista en la base de datos
        Producto producto = produRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Producto no encontrado con ID: " + id));

        // Si se envio una nueva categoria en la actualizacion, la busca y la asigna
        if (productoDto.getTipoCategoria() != null) {
            Categoria categoria = categoriaRepository.findById(productoDto.getTipoCategoria())
                    .orElseThrow(() -> new EntityNotFoundException("Categoria no encontrada con ID: " + productoDto.getTipoCategoria()));
            producto.setCategoria(categoria);
        }

        // Actualiza los atributos del producto usando los metodos set tradicionales
        producto.setNombProducto(productoDto.getNombProducto());
        producto.setPrecioProducto(productoDto.getPrecioProducto());
        producto.setEstadoProducto(productoDto.getEstadoProducto());
        producto.setStock(productoDto.getStock());

        // Guarda los cambios en la base de datos y devuelve el DTO de respuesta
        return productoMapper.toDto(produRepo.save(producto));
    }

    @Override
    @Transactional
    public void eliminarProducto(Byte id) {
        // Verifica que el producto exista antes de eliminarlo
        if (!produRepo.existsById(id)) {
            throw new EntityNotFoundException("Producto no encontrado con ID: " + id);
        }
        produRepo.deleteById(id);
    }

    // =========================================================================
    // GESTION DE INVENTARIO (AGREGAR Y QUITAR STOCK)
    // =========================================================================

    @Override
    @Transactional
    public ProductoDtoResponse agregarStock(Byte id, Integer cantidad) {
        // Valida que la cantidad a ingresar sea positiva
        if (cantidad == null || cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a agregar debe ser mayor a cero");
        }

        Producto producto = produRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Producto no encontrado con ID: " + id));

        // Suma las nuevas unidades al stock existente
        int stockActual = (producto.getStock() != null) ? producto.getStock() : 0;
        producto.setStock(stockActual + cantidad);

        // Si estaba agotado y ahora tiene unidades, pasa automaticamente a Disponible
        if (producto.getStock() > 0) {
            producto.setEstadoProducto("Disponible");
        }

        return productoMapper.toDto(produRepo.save(producto));
    }

    @Override
    @Transactional
    public ProductoDtoResponse quitarStock(Byte id, Integer cantidad) {
        // Valida que la cantidad a descontar sea positiva
        if (cantidad == null || cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a quitar debe ser mayor a cero");
        }

        Producto producto = produRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Producto no encontrado con ID: " + id));

        int stockActual = (producto.getStock() != null) ? producto.getStock() : 0;

        // Evita que el inventario quede en numeros negativos
        if (cantidad > stockActual) {
            throw new IllegalArgumentException("Stock insuficiente. Solo hay " + stockActual + " unidades disponibles.");
        }

        // Resta las unidades vendidas o retiradas
        int nuevoStock = stockActual - cantidad;
        producto.setStock(nuevoStock);

        // Si el inventario llega a 0, cambia el estado a Agotado automaticamente
        if (nuevoStock == 0) {
            producto.setEstadoProducto("Agotado");
        }

        return productoMapper.toDto(produRepo.save(producto));
    }




    @Override
    @Transactional(readOnly = true)
    public List<ProductoDtoResponse> listarPorCategoria(Byte idCategoria) {
        // Verifica que la categoria exista antes de filtrar los productos
        if (!categoriaRepository.existsById(idCategoria)) {
            throw new EntityNotFoundException("Categoria no encontrada con ID: " + idCategoria);
        }
        return produRepo.findByCategoriaIdCategoria(idCategoria)
                .stream()
                .map(productoMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoDtoResponse> listarPorEstado(String estadoProducto) {
        // Filtra los productos que coincidan con el estado solicitado
        return produRepo.findByEstadoProducto(estadoProducto)
                .stream()
                .map(productoMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoDtoResponse> filtrarPorRangoDePrecio(Float min, Float max) {
        // Valida que el precio minimo no sea mayor al precio maximo
        if (min > max) {
            throw new IllegalArgumentException("El precio minimo no puede ser mayor al precio maximo");
        }
        return produRepo.findByPrecioProductoBetween(min, max)
                .stream()
                .map(productoMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoDtoResponse> listarConStockDisponible() {
        // Devuelve todos los perfumes que tengan al menos 1 unidad en stock
        return produRepo.findByStockGreaterThan(0)
                .stream()
                .map(productoMapper::toDto)
                .toList();
    }
}
