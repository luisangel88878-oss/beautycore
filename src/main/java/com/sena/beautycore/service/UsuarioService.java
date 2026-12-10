package com.sena.beautycore.service;

import java.util.List;

import com.sena.beautycore.dtos.UsuarioDto;
import com.sena.beautycore.dtos.UsuarioDtoResponse;

public interface UsuarioService {

    UsuarioDtoResponse guardar(UsuarioDto usuarioDto);

    List<UsuarioDtoResponse> listarTodos();

    UsuarioDtoResponse buscarPorId(Long id);

    UsuarioDtoResponse buscarPorNumDoc(String numDoc);

    UsuarioDtoResponse actualizar(Long id, UsuarioDto usuarioDto);

    void eliminar(Long id);


}
