package com.example.sistema_academico.models;

import java.io.Serializable;
import java.util.Objects;

public class MeproPKModel implements Serializable {

  private static final long serialVersionUID = 1L;

  private Integer codm; // Código del Menú
  private Integer codp; // Código del Proceso

  public MeproPKModel() {
  }

  // Constructor con parámetros
  public MeproPKModel(Integer codm, Integer codp) {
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

  // equals y hashCode (importantes para claves compuestas)
  @Override
  public boolean equals(Object o) {
    if (this == o)
      return true;
    if (o == null || getClass() != o.getClass())
      return false;
    MeproPKModel that = (MeproPKModel) o;
    return Objects.equals(codm, that.codm) &&
        Objects.equals(codp, that.codp);
  }

  @Override
  public int hashCode() {
    return Objects.hash(codm, codp);
  }

  @Override
  public String toString() {
    return "MeproPKModel{" +
        "codm=" + codm +
        ", codp=" + codp +
        '}';
  }
}