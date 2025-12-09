package com.example.sistema_academico.models;

//import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "dicta")
@IdClass(DictaPKModel.class)
public class DictaModel {

  /*
   * //añadir para que conecte con front
   * 
   * @Id
   * 
   * @GeneratedValue(strategy = GenerationType.IDENTITY)
   * private Long id;
   * //--
   */
  /*
   * @EmbeddedId
   * private DictaPKModel id;
   */
  @Id
  @ManyToOne
  @JoinColumn(name = "codpar")
  private ParaleloModel paralelo;

  @Id
  @ManyToOne
  @JoinColumn(name = "codp")
  private PersonalModel docente;

  @Id
  @ManyToOne
  @JoinColumn(name = "codimat")
  private MateriaModel materia;

  @Id
  @Column(length = 10)
  private String gestion;

  @Column(length = 255)
  private String login;
  // Fecha actual
  // private LocalDate fechaAsignacion = LocalDate.now();

  private int estado = 1;

  // Getters y Setters
  public ParaleloModel getParalelo() {
    return paralelo;
  }

  public void setParalelo(ParaleloModel paralelo) {
    this.paralelo = paralelo;
  }

  public PersonalModel getDocente() {
    return docente;
  }

  public void setDocente(PersonalModel docente) {
    this.docente = docente;
  }

  public MateriaModel getMateria() {
    return materia;
  }

  public void setMateria(MateriaModel materia) {
    this.materia = materia;
  }

  public String getGestion() {
    return gestion;
  }

  public void setGestion(String gestion) {
    this.gestion = gestion;
  }

  public String getLogin() {
    return login;
  }

  public void setLogin(String login) {
    this.login = login;
  }
  /*
   * public LocalDate getFechaAsignacion() { return fechaAsignacion; }
   * 
   * //añadir el get
   * public void setFechaAsignacion(LocalDate fechaAsignacion) {
   * this.fechaAsignacion = fechaAsignacion; }
   * public int getEstado() { return estado; }
   * public void setEstado(int estado) { this.estado = estado; }
   */
}
