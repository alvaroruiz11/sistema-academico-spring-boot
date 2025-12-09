package com.example.sistema_academico.models;

import java.io.Serializable;
import java.util.Objects;

public class RolmePKModel implements Serializable {

  private static final long serialVersionUID = 1L;

  private Integer codr; // Código del Rol
  private Integer codm; // Código del Menú

  // Constructor vacío
  public RolmePKModel() {
  }

  // Constructor con parámetros
  public RolmePKModel(Integer codr, Integer codm) {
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

  // equals y hashCode (importantes para claves compuestas)
  @Override
  public boolean equals(Object o) {
    if (this == o)
      return true;
    if (o == null || getClass() != o.getClass())
      return false;
    RolmePKModel that = (RolmePKModel) o;
    return Objects.equals(codr, that.codr) &&
        Objects.equals(codm, that.codm);
  }

  @Override
  public int hashCode() {
    return Objects.hash(codr, codm);
  }

  @Override
  public String toString() {
    return "RolmePKModel{" +
        "codr=" + codr +
        ", codm=" + codm +
        '}';
  }
}