package com.sena.beautycore.models;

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

@Entity 
@Table (name = "generos")
@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
@SuperBuilder 

public class Genero {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "genero_id")
    private Byte id;

    @Column (name = "genero", nullable = false, unique = true, length = 20)
    private String nombre;

}
