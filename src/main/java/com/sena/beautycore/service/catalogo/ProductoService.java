package com.sena.beautycore.service.catalogo;

import java.util.List;

import com.sena.beautycore.dtos.catalogo.ProductoDto;



public interface ProductoService {

    // Registrar un nuevo producto
    ProductoDto guardar(ProductoDto productoDto);

    // Listar todos los productos
    List<ProductoDto> listarProductos();

    // Consultar producto por ID
    ProductoDto buscarPorId(Integer id);

    // Actualizar producto
    ProductoDto actualizarProducto(Integer id, ProductoDto productoDto);

    // Eliminar producto
    void eliminarProducto(Integer id);

}
