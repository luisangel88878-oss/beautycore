package com.sena.beautycore.service;

import java.util.List;

import com.sena.beautycore.dtos.DomiciliarioDto;
import com.sena.beautycore.dtos.DomiciliarioDtoResponse;

public interface DomiciliariosService {

    DomiciliarioDtoResponse guardar(DomiciliarioDto domiciliarioDto);

    List<DomiciliarioDtoResponse> listarTodos();

    DomiciliarioDtoResponse buscaDomId(Long id);

    DomiciliarioDtoResponse actualizar(Long id, DomiciliarioDto domiciliarioDto);

    DomiciliarioDtoResponse buscarPorDocumento(Byte tipoDocId, String numDoc);

    void eliminar(Long id);


}
