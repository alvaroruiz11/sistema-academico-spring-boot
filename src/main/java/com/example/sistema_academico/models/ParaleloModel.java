package com.example.sistema_academico.models;

import jakarta.persistence.*;

@Entity
@Table(name = "paralelos")
public class ParaleloModel {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer codpar;

  @Column(nullable = false, length = 50)
  private String nombre;

  @Column(nullable = false)
  private Integer estado;

  // Getters y Setters
  public Integer getCodpar() {
    return codpar;
  }

  public void setCodpar(Integer codpar) {
    this.codpar = codpar;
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