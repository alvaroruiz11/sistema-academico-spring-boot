package com.example.sistema_academico.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PasswordUpdateRequestDto {
  private String newPassword;

  public PasswordUpdateRequestDto() {

  }
}
