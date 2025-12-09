package com.example.sistema_academico.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "datos")
public class DatosModel {

    
	  // 1. Clave primaria compuesta mapeada con el objeto DatosPK
    @EmbeddedId
    private DatosPKModel id;

    // 2. Relación One-to-One: codp es FK a Personal.
    // Usamos 'insertable=false' y 'updatable=false' porque el valor de 'codp'
    // se gestiona desde el objeto de la clave primaria (DatosPK).
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "codp", referencedColumnName = "codp", insertable = false, updatable = false)
    @JsonIgnoreProperties({"datos"})
    private PersonalModel personal;

    // Campo auxiliar para simplificar la creación de objetos, si fuera necesario, 
    // aunque la información real viene del 'id'. Este campo no se persiste.
    @Transient 
    public String getCedula() {
        return this.id != null ? this.id.getCedula() : null;
    }
}