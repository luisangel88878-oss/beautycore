package com.sena.beautycore.service.productos;

import java.util.List;

import com.sena.beautycore.dtos.Productos.ProductoDto;
import com.sena.beautycore.dtos.Productos.ProductoDtoResponse;

public interface ProductoService {

    ProductoDtoResponse crearProducto(ProductoDto productoDto);
    List<ProductoDtoResponse> listarProductos();
    ProductoDtoResponse obtenerPorId(Byte id);
    ProductoDtoResponse actualizarProducto(Byte id, ProductoDto productoDto);
    void eliminarProducto(Byte id);

    // --- GESTION DE INVENTARIO (AGREGAR Y QUITAR STOCK) ---
    ProductoDtoResponse agregarStock(Byte id, Integer cantidad);
    ProductoDtoResponse quitarStock(Byte id, Integer cantidad);

    // --- CONSULTAS PERSONALIZADAS DEL CATALOGO ---
    List<ProductoDtoResponse> listarPorCategoria(Byte idCategoria);
    List<ProductoDtoResponse> listarPorEstado(String estadoProducto);
    List<ProductoDtoResponse> filtrarPorRangoDePrecio(Float min, Float max);
    List<ProductoDtoResponse> listarConStockDisponible();

}
