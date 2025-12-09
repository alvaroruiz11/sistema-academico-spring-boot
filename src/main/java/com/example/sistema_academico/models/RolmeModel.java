package com.example.sistema_academico.models;

import jakarta.persistence.*;

@Entity
@Table(name = "rolme")
@IdClass(RolmePKModel.class)
public class RolmeModel {

  @Id
  @Column(name = "codr", nullable = false)
  private Integer codr; // Código del Rol

  @Id
  @Column(name = "codm", nullable = false)
  private Integer codm; // Código del Menú

  // Relaciones opcionales (si quieres navegar entre entidades)
  @ManyToOne
  @JoinColumn(name = "codr", insertable = false, updatable = false)
  private RolesModel rol;

  @ManyToOne
  @JoinColumn(name = "codm", insertable = false, updatable = false)
  private MenusModel menu;

  // Constructor vacío
  public RolmeModel() {
  }

  // Constructor con parámetros
  public RolmeModel(Integer codr, Integer codm) {
    this.codr = codr;
    this.codm = codm;
  }

  // Getters y Setters
  public Integer getCodr() {
    return codr;
  }

  public void setCodr(Integer codr) {
    this.codr = codr;
  }

  public Integer getCodm() {
    return codm;
  }

  public void setCodm(Integer codm) {
    this.codm = codm;
  }

  public RolesModel getRol() {
    return rol;
  }

  public void setRol(RolesModel rol) {
    this.rol = rol;
  }

  public MenusModel getMenu() {
    return menu;
  }

  public void setMenu(MenusModel menu) {
    this.menu = menu;
  }

  @Override
  public String toString() {
    return "RolmeModel{" +
        "codr=" + codr +
        ", codm=" + codm +
        '}';
  }
}