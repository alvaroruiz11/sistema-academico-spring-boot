package com.example.sistema_academico.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "usuarios")
public class UsuarioModel {

	@Id
	@Column(name = "login", length = 10)
	String login;

	@Column(name = "estado", nullable = false)
	int estado;

	@Column(name = "password", length = 200, nullable = false)
	String password;

	@OneToOne
	@JoinColumn(name = "codp")
	@JsonManagedReference
	private PersonalModel personal;

	@ManyToMany(fetch = FetchType.EAGER)//new
	@JoinTable(name = "rolusu", joinColumns = @JoinColumn(name = "login"), inverseJoinColumns = @JoinColumn(name = "codr"))
	@JsonIgnoreProperties("usuarios")
	List<RolesModel> roles;


	// Método para obtener el Nombre Completo (de la relación con Personal)
	public String getNombreCompleto() {
		if (this.personal != null) {
			return this.personal.getNombre() + " " + this.personal.getAp() + " " + this.personal.getAm();
		}
		return this.login; // Fallback al login si no tiene datos personales
	}

	// Método para obtener los Nombres de los Roles
	public List<String> getRoleNames() {
		if (this.roles != null) {
			// Mapea la lista de RolesModel a una lista de String (solo el nombre)
			return this.roles.stream().map(RolesModel::getNombre).toList();
		}
		return List.of();
	}
}
