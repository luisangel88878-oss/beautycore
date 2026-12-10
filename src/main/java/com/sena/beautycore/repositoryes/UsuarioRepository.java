package com.sena.beautycore.repositoryes;



import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.beautycore.models.TipoDocumento;
import com.sena.beautycore.models.Usuario;
import java.util.Optional;


public interface UsuarioRepository extends JpaRepository<Usuario, Long>{



    // metodo para verificar si un usuario ya existe en la base de datos
    // esto es para validar que no se repita el tipo de documento y el numero de
    // documento


    boolean existsByTipoDocAndNumDoc(TipoDocumento tipoDoc, String NumDoc);

    // Metodo para buscar un usuario por numero de documento

    Usuario findByNumDoc(String NumDoc);

    // Buscar usuario por correo para autenticación / seguridad
    Optional<Usuario> findByCorrIgnoreCase(String correo);

}
