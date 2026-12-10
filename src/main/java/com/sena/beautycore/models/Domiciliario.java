package com.sena.beautycore.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table (name = "domiciliarios")
@PrimaryKeyJoinColumn (name = "domiciliario_id")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder

public class Domiciliario extends Usuario {

    @Column(name = "tipo_vehiculo", nullable = false, length = 30)
    private String tipoVehiculo;

    @Column(name = "placa", length = 15, unique = true)
    private String placa;

    @Column(name = "zona_entrega", nullable = false, length = 80)
    private String zonaEntrega;

}
