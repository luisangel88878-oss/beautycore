package com.sena.beautycore.repositoryes;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.beautycore.models.pedidos.MetodoPago;

public interface MetodoPagoRepository extends JpaRepository <MetodoPago, Integer> {

}
