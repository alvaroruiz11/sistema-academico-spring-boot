package com.example.sistema_academico.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.sistema_academico.models.RolesModel;

public interface RolesRepo extends JpaRepository<RolesModel, Integer> {

}
