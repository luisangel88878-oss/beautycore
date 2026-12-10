package com.sena.beautycore.repositoryes;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sena.beautycore.models.auth.Rol;

public interface RolRepository extends JpaRepository <Rol, Byte> {

    // metodo para buscar un rol por su nombre
    
    @Query("SELECT r FROM Rol r WHERE r.nom_rol = :nombre")
    Optional<Rol> findByNom_rol(String nombre);

}
 
