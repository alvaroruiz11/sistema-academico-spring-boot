package com.example.sistema_academico.models;

import java.io.Serializable;
import java.util.Objects;

/**
 * Clase para clave primaria compuesta de itemat (opcional)
 * Solo necesaria si quieres usar @IdClass en ItematModel
 */
public class ItematPKModel implements Serializable {

  private Integer codimat;
  private Integer codi; // referencia al item

  public ItematPKModel() {
  }

  public ItematPKModel(Integer codimat, Integer codi) {
    this.codimat = codimat;
    this.codi = codi;
  }

  public Integer getCodimat() {
    return codimat;
  }

  public void setCodimat(Integer codimat) {
    this.codimat = codimat;
  }

  public Integer getCodi() {
    return codi;
  }

  public void setCodi(Integer codi) {
    this.codi = codi;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o)
      return true;
    if (!(o instanceof ItematPKModel))
      return false;
    ItematPKModel that = (ItematPKModel) o;
    return Objects.equals(getCodimat(), that.getCodimat()) &&
        Objects.equals(getCodi(), that.getCodi());
  }

  @Override
  public int hashCode() {
    return Objects.hash(getCodimat(), getCodi());
  }
}
