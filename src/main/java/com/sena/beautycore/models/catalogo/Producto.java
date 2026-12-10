package com.sena.beautycore.models.catalogo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table (name = "productos")
@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
@SuperBuilder 

public class Producto {


    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto")
    private Byte idProducto;

    // Relación muchos-a-uno con la entidad Categoria
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo_categoria", nullable = false)
    private Categoria categoria;

    @Column(name = "nombre_producto", nullable = false, length = 30)
    private String nombProducto;

    @Column(name = "precio_producto")
    private Float precioProducto;

    @Column(name = "estado_producto", length = 30)
    private String estadoProducto;

    @Column(name = "stock")
    private Integer stock;




}
