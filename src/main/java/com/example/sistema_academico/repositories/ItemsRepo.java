package com.example.sistema_academico.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.sistema_academico.models.ItemsModel;

import java.util.List;

@Repository
public interface ItemsRepo extends JpaRepository<ItemsModel, Integer> {

  List<ItemsModel> findByEstado(Integer estado);
}
