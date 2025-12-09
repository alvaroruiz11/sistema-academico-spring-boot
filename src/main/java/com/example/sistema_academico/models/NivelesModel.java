package com.example.sistema_academico.models;

import jakarta.persistence.*;

@Entity
@Table(name = "niveles")
public class NivelesModel {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "codn")
  private Integer codn;

  @Column(name = "nombre", nullable = false, length = 50)
  private String nombre;

  @Column(name = "estado", nullable = false)
  private Integer estado; // 1 = activo, 0 = inactivo

  public NivelesModel() {
  }

  public NivelesModel(Integer codn, String nombre, Integer estado) {
    this.codn = codn;
    this.nombre = nombre;
    this.estado = estado;
  }

  public Integer getCodn() {
    return codn;
  }

  public void setCodn(Integer codn) {
    this.codn = codn;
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
