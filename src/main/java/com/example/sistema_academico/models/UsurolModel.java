package com.example.sistema_academico.models;

import jakarta.persistence.*;

@Entity
@IdClass(UsurolPKModel.class)
@Table(name = "usurol")
public class UsurolModel {

  @Id
  @Column(name = "login")
  private String login; // <-- ahora String

  @Id
  @Column(name = "codr")
  private Integer codr;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "login", insertable = false, updatable = false)
  private UsuarioModel usuario; // usa login

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "codr", insertable = false, updatable = false)
  private RolesModel rol;

  public UsurolModel() {
  }

  public UsurolModel(String login, Integer codr) {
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
}
