package com.example.sistema_academico.models;

import jakarta.persistence.*;

@Entity
@Table(name = "materias")
public class MateriaModel {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer codimat;

  @Column(nullable = false, length = 100)
  private String nombre;

  @Column(nullable = false)
  private Integer estado;

  // Getters y Setters
  public Integer getCodimat() {
    return codimat;
  }

  public void setCodimat(Integer codimat) {
    this.codimat = codimat;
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