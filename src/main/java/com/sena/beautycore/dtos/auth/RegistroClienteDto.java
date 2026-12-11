package com.sena.beautycore.dtos.auth;

import lombok.Data;

@Data
public class RegistroClienteDto {
    private String nombreCompleto;
    private String fechaNacimiento;
    private String genero;
    private String tipoDocumento;
    private String numeroDocumento;
    private String correo;
    private String celular;
    private String direccion;
    private String barrio;
    private String localidad;
    private String password;
}