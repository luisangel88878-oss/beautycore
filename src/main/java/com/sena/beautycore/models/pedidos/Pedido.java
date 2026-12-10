package com.sena.beautycore.models.pedidos;

import java.time.LocalDate;

import com.sena.beautycore.models.Cliente;
import com.sena.beautycore.models.Domiciliario;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "pedidos")
@Getter 
@Setter 
@SuperBuilder 
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id_Pedido")
    private Byte idPedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FKCliente", nullable = false)
    private Cliente cliente;

    // Puede ir null al inicio mientras el administrador asigna un domiciliario
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FKDomiciliario")
    private Domiciliario domiciliario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FKEstado_Pedido", nullable = false)
    private EstadoPedido estadoPedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FKMetodoPago", nullable = false)
    private MetodoPago metodoPago;

    @Column(name = "NumeroPedido", length = 10)
    private String numeroPedido;

    @Column(name = "FechaPedido")
    private LocalDate fechaPedido;


}
