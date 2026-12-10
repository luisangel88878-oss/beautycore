package com.sena.beautycore.models.catalogo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

/**
 * Entidad JPA que representa la tabla 'categorias' en la base de datos.
 * Almacena las categorías de perfumes (ej: Femenina, Masculina, Unisex, Sets).
 */

@Entity 
@Table (name = "categorias")
@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
@SuperBuilder 

public class Categoria {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "id_categoria")
    private Byte idCategoria;

    
    // Nombre único y obligatorio de la categoría (máximo 50 caracteres)
    @Column (name = "nombre_categoria", nullable = false , unique = true, length = 50)
    private String nombCategoria;
}
