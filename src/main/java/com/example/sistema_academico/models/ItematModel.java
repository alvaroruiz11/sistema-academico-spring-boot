package com.example.sistema_academico.models;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "itemat")
public class ItematModel {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "codimat")
  private Integer codimat;

  @Column(name = "nombre", nullable = false, length = 100)
  private String nombre;

  @Column(name = "estado", nullable = false)
  private Integer estado;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "codi", nullable = false)
  private ItemsModel item;

  @Column(name = "gestion", length = 10)
  private String gestion;

  @Column(name = "ponderacion", precision = 5, scale = 2)
  private BigDecimal ponderacion;

  public ItematModel() {
  }

  // Getters y setters
  public Integer getCodimat() {
    return codimat;
  }

  public void setCodimat(Integer codimat) {
    this.codimat = codimat;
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

  public ItemsModel getItem() {
    return item;
  }

  public void setItem(ItemsModel item) {
    this.item = item;
  }

  public String getGestion() {
    return gestion;
  }

  public void setGestion(String gestion) {
    this.gestion = gestion;
  }

  public BigDecimal getPonderacion() {
    return ponderacion;
  }

  public void setPonderacion(BigDecimal ponderacion) {
    this.ponderacion = ponderacion;
  }
}
