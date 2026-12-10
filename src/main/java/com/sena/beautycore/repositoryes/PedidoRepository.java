package com.sena.beautycore.repositoryes;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.beautycore.models.pedidos.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Integer>{

    // Retorna Optional para evitar NullPointerException si el codigo de pedido no existe.
    Optional<Pedido> findByNumeroPedido(String numeroPedido);

    // Navega por la relacion cliente -> idUsuario para traer todo el historial de compras de un cliente.
    // (Si en tu clase padre Usuario el atributo @Id se llama distinto a 'idUsuario', ajusta 'IdUsuario').
    // Navega por la relacion cliente -> id para traer el historial de compras de un
    // cliente
    List<Pedido> findByClienteId(Long idCliente);

    // Filtra los pedidos asignados a un domiciliario especifico
    List<Pedido> findByDomiciliarioId(Long idDomiciliario);

    // Filtra los pedidos segun su estado (ej: Pendiente, En camino, Entregado).
    List<Pedido> findByEstadoPedidoIdEstadoPedido(Byte idEstadoPedido);

    // Filtra los pedidos realizados en una fecha exacta.
    List<Pedido> findByFechaPedido(LocalDate fechaPedido);

}
