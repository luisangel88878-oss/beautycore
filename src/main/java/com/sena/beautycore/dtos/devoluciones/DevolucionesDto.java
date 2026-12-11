package com.sena.beautycore.dtos.devoluciones;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DevolucionesDto {

    private Integer idDevoluciones;
    private String metodoReembolso;
    private LocalDate fechaSolicitud;
    private String estado;
    private LocalDateTime fechaRegistro;
    private BigDecimal montoReembolso;
    private String motivo;
    private Boolean reembolsoAutorizado;

}
