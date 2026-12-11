package com.sena.beautycore.service.auth;

import java.util.List;

import com.sena.beautycore.dtos.auth.LoginRequestDto;
import com.sena.beautycore.dtos.auth.RegistroClienteDto;
import com.sena.beautycore.dtos.auth.UsuarioAuthCreateDto;
import com.sena.beautycore.dtos.auth.UsuarioAuthResponseDto;

public interface UsuarioAuthService {

    // Registrar un nuevo usuario de autenticación
    UsuarioAuthResponseDto guardar(UsuarioAuthCreateDto usuarioAuthCreateDTO);

    // Registrar cliente nuevo junto con sus credenciales de acceso
    UsuarioAuthResponseDto registrarCliente(RegistroClienteDto dto);

    // Listar todos los usuarios de autenticación
    List<UsuarioAuthResponseDto> listarTodos();

    // Consultar usuario de autenticación por ID
    UsuarioAuthResponseDto buscarPorId(Long id);

    // Iniciar sesión
    UsuarioAuthResponseDto login(LoginRequestDto request);

    // Eliminar usuario de autenticación
    void eliminar(Long id);
}
