package com.sena.beautycore.serviceImplement.pedidos;


import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.beautycore.dtos.pedidos.DetallePedidoDto;
import com.sena.beautycore.mappers.pedidos.DetallePedidoMapper;
import com.sena.beautycore.models.catalogo.Producto;
import com.sena.beautycore.models.pedidos.DetallePedido;
import com.sena.beautycore.models.pedidos.Pedido;
import com.sena.beautycore.repositoryes.DetallePedidoRepository;
import com.sena.beautycore.repositoryes.PedidoRepository;
import com.sena.beautycore.repositoryes.ProductoRepository;
import com.sena.beautycore.service.pedidos.DetallePedidoService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class DetallePedidoServiceImpl implements DetallePedidoService {

    private final DetallePedidoRepository detallePedidoRepository;
    private final DetallePedidoMapper detallePedidoMapper;
    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;

    // 1. Guardar detalle de pedido
    @Override
    public DetallePedidoDto guardar(DetallePedidoDto detallePedidoDto) {

        DetallePedido detallePedido =
                detallePedidoMapper.toEntidad(detallePedidoDto);

        detallePedido.setId_Detalle_Pedido(null);

        Pedido pedido = pedidoRepository.findById(detallePedidoDto.getIdPedido())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Pedido no encontrado"));

        Producto producto = productoRepository.findById(detallePedidoDto.getIdProducto())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Producto no encontrado"));

        detallePedido.setPedido(pedido);
        detallePedido.setProducto(producto);

        DetallePedido guardado = detallePedidoRepository.save(detallePedido);

        return convertirDto(guardado);
    }

    // 2. Listar todos los detalles de pedido
    @Override
    @Transactional(readOnly = true)
    public List<DetallePedidoDto> listarTodos() {

        return detallePedidoRepository.findAll()
                .stream()
                .map(this::convertirDto)
                .toList();
    }

    // 3. Consultar detalle de pedido por ID
    @Override
    @Transactional(readOnly = true)
    public DetallePedidoDto buscarPorId(Integer id) {

        DetallePedido detallePedido = detallePedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Detalle de pedido no encontrado: " + id));

        return convertirDto(detallePedido);
    }

    // 4. Actualizar detalle de pedido
    @Override
    public DetallePedidoDto actualizar(Integer id, DetallePedidoDto detallePedidoDto) {

        DetallePedido detallePedido = detallePedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Detalle de pedido no encontrado: " + id));

        detallePedido.setCantidad(detallePedidoDto.getCantidad());
        detallePedido.setPrecioVenta(detallePedidoDto.getPrecioVenta());

        Pedido pedido = pedidoRepository.findById(detallePedidoDto.getIdPedido())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Pedido no encontrado"));

        Producto producto = productoRepository.findById(detallePedidoDto.getIdProducto())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Producto no encontrado"));

        detallePedido.setPedido(pedido);
        detallePedido.setProducto(producto);

        DetallePedido actualizado = detallePedidoRepository.save(detallePedido);

        return convertirDto(actualizado);
    }

    // 5. Eliminar detalle de pedido
    @Override
    public void eliminar(Integer id) {

        DetallePedido detallePedido = detallePedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Detalle de pedido no encontrado: " + id));

        detallePedidoRepository.delete(detallePedido);
    }

    // 6. Calcular subtotal de un detalle
    @Override
    @Transactional(readOnly = true)
    public BigDecimal calcularSubtotal(Integer id) {

        DetallePedido detallePedido = detallePedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Detalle de pedido no encontrado: " + id));

        return calcularSubtotalEntity(detallePedido);
    }

    // 7. Calcular total de todos los detalles
    @Override
    @Transactional(readOnly = true)
    public BigDecimal calcularTotalDetalles() {

        return detallePedidoRepository.findAll()
                .stream()
                .map(this::calcularSubtotalEntity)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // Método auxiliar para calcular subtotal
    private BigDecimal calcularSubtotalEntity(DetallePedido detallePedido) {

        if (detallePedido.getCantidad() == null ||
                detallePedido.getPrecioVenta() == null) {
            return BigDecimal.ZERO;
        }

        return BigDecimal.valueOf(detallePedido.getPrecioVenta())
                .multiply(BigDecimal.valueOf(detallePedido.getCantidad()));
    }

    // Método auxiliar para convertir a DTO
    private DetallePedidoDto convertirDto(DetallePedido detallePedido) {

        DetallePedidoDto dto = detallePedidoMapper.toDto(detallePedido);

        dto.setIdDetallePedido(detallePedido.getId_Detalle_Pedido());
        dto.setSubtotal(calcularSubtotalEntity(detallePedido));

        if (detallePedido.getPedido() != null) {
            dto.setIdPedido(detallePedido.getPedido().getId_pedido());
        }

        if (detallePedido.getProducto() != null) {
            dto.setIdProducto(detallePedido.getProducto().getId_pro());
        }

        return dto;
    }
}
