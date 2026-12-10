package com.sena.beautycore.models;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "usuarios")
@Inheritance(strategy = InheritanceType.JOINED)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder

public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch =FetchType.LAZY)
    @JoinColumn(name = "tipo_doc", nullable = false)
    private TipoDocumento tipoDoc;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "genero_id", nullable = true)
    private Genero genero;

    @Column(name = "num_doc", nullable = false, length = 30)
    private String numDoc;

    @Column(name = "nombres", nullable = false, length = 70)
    private String nom;

    @Column(name = "apellidos", nullable = false, length = 70)
    private String ape;

    @Column(name ="direccion", length = 100)
    private String dir;

    @Column(name = "telefono", length = 20)
    private String tel;

    @Column(nullable = false)
    private String password;

    // No es necesario agregar Departamento, ya que lo obtenemos mediante la ciudad.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ciudad_codigo", nullable = false)
    private Ciudad ciudad;

    @Column(name = "fecha_nacimiento", length = 20  )
    private LocalDate fechaNacimiento;

    @Column(name = "correoEle", length = 100)
    private String correo;

}
