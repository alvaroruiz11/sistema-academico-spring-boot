package com.example.sistema_academico.models;

import jakarta.persistence.*;

@Entity
@Table(name = "items")
public class ItemsModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codi")
    private Integer codi;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "estado", nullable = false)
    private Integer estado; // 1 = activo, 0 = inactivo

    public ItemsModel() {}

    public ItemsModel(Integer codi, String nombre, Integer estado) {
        this.codi = codi;
        this.nombre = nombre;
        this.estado = estado;
    }

    public Integer getCodi() {
        return codi;
    }

    public void setCodi(Integer codi) {
        this.codi = codi;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getEstado() {
        return estado;
    }

    public void setEstado(Integer estado) {
        this.estado = estado;
    }
}
