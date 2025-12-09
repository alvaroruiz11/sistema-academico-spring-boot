package com.example.sistema_academico.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.sistema_academico.models.MenusModel;

public interface MenusRepo extends JpaRepository<MenusModel, Integer> {
  // aqui todas las consultas compplejas

}
