package com.example.sistema_academico.models;

import java.io.Serializable;
import java.util.Objects;

public class DictaPKModel implements Serializable {
  private Integer paralelo;
  private Integer docente;
  private Integer materia;
  private String gestion;

  // Constructor vacío
  public DictaPKModel() {
  }

  // Getters y Setters
  public Integer getParalelo() {
    return paralelo;
  }

  public void setParalelo(Integer paralelo) {
    this.paralelo = paralelo;
  }

  public Integer getDocente() {
    return docente;
  }

  public void setDocente(Integer docente) {
    this.docente = docente;
  }

  public Integer getMateria() {
    return materia;
  }

  public void setMateria(Integer materia) {
    this.materia = materia;
  }

  public String getGestion() {
    return gestion;
  }

  public void setGestion(String gestion) {
    this.gestion = gestion;
  }

  // hashCode y equals
  @Override
  public boolean equals(Object o) {
    if (this == o)
      return true;
    if (!(o instanceof DictaPKModel))
      return false;
    DictaPKModel that = (DictaPKModel) o;
    return Objects.equals(paralelo, that.paralelo) &&
        Objects.equals(docente, that.docente) &&
        Objects.equals(materia, that.materia) &&
        Objects.equals(gestion, that.gestion);
  }

  @Override
  public int hashCode() {
    return Objects.hash(paralelo, docente, materia, gestion);
  }
}
