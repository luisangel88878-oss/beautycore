package com.sena.beautycore.models.devoluciones;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "devoluciones")
public class Devoluciones {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "devoluciones")
    private Integer id_devolu;

    @Column(name = "metodo_reembolso")
    private String metodoReembolso;

    @Column(name = "fecha_solicitud")
    private LocalDate fechaSolicitud;

    @Column(name = "estado")
    private String estado;

    @Column(name = "fecha_registro")
    private LocalDateTime fechaRegistro;

    @Column(name = "monto_reembolso")
    private BigDecimal montoReembolso;

    @Column(name = "motivo")
    private String motivo;

    @Column(name = "reembolso_autorizado")
    private Boolean reembolsoAutorizado;

    
}

