package com.sena.beautycore.service;

import java.util.List;

import com.sena.beautycore.dtos.AdministradorDto;
import com.sena.beautycore.dtos.AdministradorDtoResponse;

public interface AdministradorService {

    AdministradorDtoResponse guardar(AdministradorDto administradorDto);

    List<AdministradorDtoResponse> listarTodos();

    AdministradorDtoResponse buscarId(Long id);

    AdministradorDtoResponse actualizar(Long id, AdministradorDto administradorDto);

    AdministradorDtoResponse buscarPorDocumento(Byte tipoDocId, String numDoc);

    void eliminar(Long id);

}
