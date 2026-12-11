package com.sena.beautycore.dtos.auth;

import java.time.LocalDateTime;
import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioAuthResponseDto {

    private Long id;
    private Long usuarioId;
    private String correoUsuario;
    private String user;
    private String token;
    private String tipoToken;
    private boolean habilitado;
    private Integer intentosFallidos;
    private LocalDateTime bloqueadoHasta;
    private Set<String> roles;
}
