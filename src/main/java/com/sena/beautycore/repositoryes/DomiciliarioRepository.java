package com.sena.beautycore.repositoryes;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.beautycore.models.Domiciliario;

public interface DomiciliarioRepository extends JpaRepository<Domiciliario, Long> {

    Optional<Domiciliario> findByNumDoc(String numDoc);

    Optional<Domiciliario> findByTipoDocIdAndNumDoc(Byte tipoDoc, String numDoc);
}
