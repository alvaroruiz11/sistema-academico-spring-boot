package com.example.sistema_academico.models;

import jakarta.persistence.*;

@Entity
@Table(name = "mepro")
@IdClass(MeproPKModel.class)
public class MeproModel {

  @Id
  @Column(name = "codm", nullable = false)
  private Integer codm; // Código del Menú

  @Id
  @Column(name = "codp", nullable = false)
  private Integer codp; // Código del Proceso

  @ManyToOne
  @JoinColumn(name = "codm", insertable = false, updatable = false)
  private MenusModel menu;

  @ManyToOne
  @JoinColumn(name = "codp", insertable = false, updatable = false)
  private ProcesosModel proceso;

  // Constructor vacío
  public MeproModel() {
  }

  // Constructor con parámetros
  public MeproModel(Integer codm, Integer codp) {
    this.codm = codm;
    this.codp = codp;
  }

  // Getters y Setters
  public Integer getCodm() {
    return codm;
  }

  public void setCodm(Integer codm) {
    this.codm = codm;
  }

  public Integer getCodp() {
    return codp;
  }

  public void setCodp(Integer codp) {
    this.codp = codp;
  }

  public MenusModel getMenu() {
    return menu;
  }

  public void setMenu(MenusModel menu) {
    this.menu = menu;
  }

  public ProcesosModel getProceso() {
    return proceso;
  }

  public void setProceso(ProcesosModel proceso) {
    this.proceso = proceso;
  }

  @Override
  public String toString() {
    return "MeproModel{" +
        "codm=" + codm +
        ", codp=" + codp +
        '}';
  }
}