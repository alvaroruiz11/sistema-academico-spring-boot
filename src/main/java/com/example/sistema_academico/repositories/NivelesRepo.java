package com.example.sistema_academico.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.sistema_academico.models.NivelesModel;

import java.util.List;

@Repository
public interface NivelesRepo extends JpaRepository<NivelesModel, Integer> {

  List<NivelesModel> findByEstado(Integer estado); // 1 = activo, 0 = inactivo
}
