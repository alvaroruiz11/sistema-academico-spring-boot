package com.example.sistema_academico.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.sistema_academico.models.ItematModel;

import java.util.List;

@Repository
public interface ItematRepo extends JpaRepository<ItematModel, Integer> {

  List<ItematModel> findByEstado(Integer estado);

  List<ItematModel> findByItem_Codi(Integer codi);
}
