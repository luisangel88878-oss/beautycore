package com.sena.beautycore.models.devoluciones;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "pedido_devolucion")
public class PedidoDevolucion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pedidoDevolucion")
    private Integer idPedidoDevolucion;

    @Column(name = "motivoDevolucion")
    private String motivoDevolucion;
}
