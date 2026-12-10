package com.sena.beautycore.repositoryes;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.beautycore.models.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByNumDoc(String numDoc);

    // es posible que dos usuario compartan el mismo numero de documento, pero el
    // tipo de documento es unico, por lo que se puede buscar un usuario por su
    // numero de documento y tipo de documento

    Optional<Cliente> findByTipoDocIdAndNumDoc(Byte tipoDoc, String numDoc);

}
