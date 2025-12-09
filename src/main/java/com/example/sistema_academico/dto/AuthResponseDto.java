package com.example.sistema_academico.dto;

import java.util.List;

import com.example.sistema_academico.models.PersonalModel;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponseDto {
  private String token;
  private String login;
  private String nombre;
  private List<String> cedula;
  private PersonalModel personal;
  private List<String> roles;
}
