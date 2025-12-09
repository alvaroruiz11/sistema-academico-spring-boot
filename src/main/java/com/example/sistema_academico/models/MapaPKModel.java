package com.example.sistema_academico.models;

import java.io.Serializable;
import java.util.Objects;

public class MapaPKModel implements Serializable {

  private Integer codpar;
  private Integer codimat; // referencia a Itemat

  public MapaPKModel() {
  }

  public MapaPKModel(Integer codpar, Integer codimat) {
    this.codpar = codpar;
    this.codimat = codimat;
  }

  public Integer getCodpar() {
    return codpar;
  }

  public void setCodpar(Integer codpar) {
    this.codpar = codpar;
  }

  public Integer getCodimat() {
    return codimat;
  }

  public void setCodimat(Integer codimat) {
    this.codimat = codimat;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o)
      return true;
    if (!(o instanceof MapaPKModel))
      return false;
    MapaPKModel that = (MapaPKModel) o;
    return Objects.equals(getCodpar(), that.getCodpar()) &&
        Objects.equals(getCodimat(), that.getCodimat());
  }

  @Override
  public int hashCode() {
    return Objects.hash(getCodpar(), getCodimat());
  }
}
