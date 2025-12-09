package com.example.sistema_academico.models;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.io.Serializable;

@Data // Incluye Getter, Setter, equals, hashCode (esenciales para PK)
@NoArgsConstructor
@AllArgsConstructor
@Embeddable // Indica que esta clase es un componente de clave primaria
public class DatosPKModel implements Serializable {

    // codp: Parte de la PK y FK a Personal.
    @Column(name = "codp", nullable = false)
    private Integer codp;

    // cedula: Parte de la PK.
    @Column(name = "cedula", length = 10, nullable = false)
    private String cedula;
    
    //new//
    /*
    @Column(name = "codpar", nullable = false)
    private Long codParalelo;

    @Column(name = "codp", nullable = false)
    private Long codDocente;

    @Column(name = "codimat", nullable = false)
    private Long codMateria;

    @Column(length = 10, nullable = false)
    private String gestion;
    */
}