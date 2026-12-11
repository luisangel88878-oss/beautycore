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
@Table(name = "metodos_pago")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class MetodoPago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_metodo_pago")
    private Integer id_Metodo_Pago;

    @Column(name = "nombre_metodo_pago", nullable = false)
    private String nombreMetodoPago;

    public boolean validarMetodo() {
        return nombreMetodoPago != null && !nombreMetodoPago.isBlank();
    }
}
