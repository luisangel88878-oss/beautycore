package com.sena.beautycore.controllers.pedidos;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sena.beautycore.dtos.pedidos.PedidoDto;
import com.sena.beautycore.dtos.pedidos.PedidoDtoResponse;
import com.sena.beautycore.service.pedidos.PedidoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping ("api/pedidos")
@RequiredArgsConstructor 
@CrossOrigin(origins = "*")

public class PedidoController {

    private final PedidoService pedidoService;

    // 1. Crear pedido: POST http://localhost:8080/api/pedidos
    @PostMapping
    public ResponseEntity<PedidoDtoResponse> crearPedido(@Valid @RequestBody PedidoDto pedidoDto) {
        return new ResponseEntity<>(pedidoService.crearPedido(pedidoDto), HttpStatus.CREATED);
    }

    // 2. Listar todos: GET http://localhost:8080/api/pedidos
    @GetMapping
    public ResponseEntity<List<PedidoDtoResponse>> listarPedidos() {
        return ResponseEntity.ok(pedidoService.listarPedidos());
    }

    // 3. Buscar por ID: GET http://localhost:8080/api/pedidos/1
    @GetMapping("/{id}")
    public ResponseEntity<PedidoDtoResponse> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(pedidoService.obtenerPorId(id));
    }

    // 4. Actualizar pedido completo: PUT http://localhost:8080/api/pedidos/1
    @PutMapping("/{id}")
    public ResponseEntity<PedidoDtoResponse> actualizarPedido(
            @PathVariable Integer id,
            @Valid @RequestBody PedidoDto pedidoDto) {
        return ResponseEntity.ok(pedidoService.actualizarPedido(id, pedidoDto));
    }

    // 5. Eliminar pedido: DELETE http://localhost:8080/api/pedidos/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPedido(@PathVariable Integer id) {
        pedidoService.eliminarPedido(id);
        return ResponseEntity.noContent().build();
    }

    // @PatchMapping: Actualizaciones parciales (modifica solo un dato sin reenviar todo el pedido).
    // 6. Asignar domiciliario: PATCH http://localhost:8080/api/pedidos/1/domiciliario/2
    @PatchMapping("/{idPedido}/domiciliario/{idDomiciliario}")
    public ResponseEntity<PedidoDtoResponse> asignarDomiciliario(
            @PathVariable Integer idPedido,
            @PathVariable Long idDomiciliario) {
        return ResponseEntity.ok(pedidoService.asignarDomiciliario(idPedido, idDomiciliario));
    }

    // 7. Cambiar estado del pedido: PATCH http://localhost:8080/api/pedidos/1/estado/2
    @PatchMapping("/{idPedido}/estado/{idEstadoPedido}")
    public ResponseEntity<PedidoDtoResponse> cambiarEstado(
            @PathVariable Integer idPedido,
            @PathVariable Byte idEstadoPedido) {
        return ResponseEntity.ok(pedidoService.cambiarEstado(idPedido, idEstadoPedido));
    }

    // 8. Buscar por numero de pedido: GET http://localhost:8080/api/pedidos/numero/PED-001
    @GetMapping("/numero/{numeroPedido}")
    public ResponseEntity<PedidoDtoResponse> buscarPorNumero(@PathVariable String numeroPedido) {
        return ResponseEntity.ok(pedidoService.buscarPorNumeroPedido(numeroPedido));
    }

    // 9. Historial de pedidos de un cliente: GET http://localhost:8080/api/pedidos/cliente/1
    @GetMapping("/cliente/{idCliente}")
    public ResponseEntity<List<PedidoDtoResponse>> listarPorCliente(@PathVariable Long idCliente) {
        return ResponseEntity.ok(pedidoService.listarPorCliente(idCliente));
    }

    // 10. Pedidos asignados a un domiciliario: GET http://localhost:8080/api/pedidos/domiciliario/2
    @GetMapping("/domiciliario/{idDomiciliario}")
    public ResponseEntity<List<PedidoDtoResponse>> listarPorDomiciliario(@PathVariable Long idDomiciliario) {
        return ResponseEntity.ok(pedidoService.listarPorDomiciliario(idDomiciliario));
    }

    // 11. Filtrar por estado: GET http://localhost:8080/api/pedidos/estado/1
    @GetMapping("/estado/{idEstadoPedido}")
    public ResponseEntity<List<PedidoDtoResponse>> listarPorEstado(@PathVariable Byte idEstadoPedido) {
        return ResponseEntity.ok(pedidoService.listarPorEstado(idEstadoPedido));
    }

    // @DateTimeFormat: Convierte el texto de la URL (ej: 2026-12-07) a LocalDate de Java.
    // 12. Filtrar por fecha: GET http://localhost:8080/api/pedidos/fecha?fecha=2026-12-07
    @GetMapping("/fecha")
    public ResponseEntity<List<PedidoDtoResponse>> listarPorFecha(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return ResponseEntity.ok(pedidoService.listarPorFecha(fecha));
    }

}
