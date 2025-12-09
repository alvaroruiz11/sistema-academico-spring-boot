package com.example.sistema_academico.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.sistema_academico.models.MapaModel;

import java.util.List;

@Repository
public interface MapaRepo extends JpaRepository<MapaModel, Integer> {

  List<MapaModel> findByEstado(Integer estado);

  List<MapaModel> findByItemat_Codimat(Integer codimat);
}
