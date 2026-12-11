package com.sena.beautycore.models.devoluciones;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;


@Entity
@Table(name = "metodos_reembolso")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class MetodoReembolso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_metodo_reembolso")
    private Integer idMetReem;

    @Column(name = "nombre", nullable = false, unique = true, length = 60)
    private String nomb;

    @Column(name = "descripcion", length = 200)
    private String desc;

    @Builder.Default
    @Column(name = "activo", nullable = false)
    private Boolean act = true;

}