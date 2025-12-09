package com.example.sistema_academico.models;

import java.io.Serializable;
import java.util.Objects;

public class UsurolPKModel implements Serializable {

  private String login; // <-- ahora es VARCHAR
  private Integer codr;

  public UsurolPKModel() {
  }

  public UsurolPKModel(String login, Integer codr) {
    this.login = login;
    this.codr = codr;
  }

  public String getLogin() {
    return login;
  }

  public void setLogin(String login) {
    this.login = login;
  }

  public Integer getCodr() {
    return codr;
  }

  public void setCodr(Integer codr) {
    this.codr = codr;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o)
      return true;
    if (o == null || getClass() != o.getClass())
      return false;
    UsurolPKModel that = (UsurolPKModel) o;
    return Objects.equals(login, that.login) &&
        Objects.equals(codr, that.codr);
  }

  @Override
  public int hashCode() {
    return Objects.hash(login, codr);
  }
}
