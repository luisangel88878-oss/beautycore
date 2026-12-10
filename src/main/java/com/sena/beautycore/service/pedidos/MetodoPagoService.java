package com.sena.beautycore.service.pedidos;

import java.util.List;

import com.sena.beautycore.dtos.pedidos.MetodoPagoDto;

public interface MetodoPagoService {

    MetodoPagoDto crearMetodoPago(MetodoPagoDto dto);
    List<MetodoPagoDto> listarMetodosPago();
    MetodoPagoDto obtenerPorId(Byte id);
    MetodoPagoDto actualizarMetodoPago(Byte id, MetodoPagoDto dto);
    void eliminarMetodoPago(Byte id);

}
