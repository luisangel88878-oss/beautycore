package com.sena.beautycore.models.pedidos;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity 
@Table (name = "estado_pedido")
@Getter 
@Setter 
@SuperBuilder 
@NoArgsConstructor 
@AllArgsConstructor 

public class EstadoPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDEstadoPedido")
    private Byte idEstadoPedido;

    @Column(name = "NombreEstado", length = 30, nullable = false)
    private String nombreEstado;

}
