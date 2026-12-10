package com.sena.beautycore.repositoryes;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.beautycore.models.Administrador;

public interface AdministradorRepository extends JpaRepository<Administrador, Long> {

    Optional<Administrador> findByNumDoc(String numDoc);

    Optional<Administrador> findByTipoDocIdAndNumDoc(Byte tipoDoc, String numDoc);

}
