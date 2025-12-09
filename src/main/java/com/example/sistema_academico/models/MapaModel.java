package com.example.sistema_academico.models;

import jakarta.persistence.*;

@Entity
@Table(name = "mapa")
public class MapaModel {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "codpar")
  private Integer codpar;

  @Column(name = "nombre", nullable = false, length = 100)
  private String nombre;

  @Column(name = "estado", nullable = false)
  private Integer estado;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "codimat")
  private ItematModel itemat;

  @Column(name = "gestion", length = 10)
  private String gestion;

  public MapaModel() {
  }

  // Getters y setters
  public Integer getCodpar() {
    return codpar;
  }

  public void setCodpar(Integer codpar) {
    this.codpar = codpar;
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

  public ItematModel getItemat() {
    return itemat;
  }

  public void setItemat(ItematModel itemat) {
    this.itemat = itemat;
  }

  public String getGestion() {
    return gestion;
  }

  public void setGestion(String gestion) {
    this.gestion = gestion;
  }
}
