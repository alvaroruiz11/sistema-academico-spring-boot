package com.example.sistema_academico.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.sistema_academico.models.MeproModel;
import com.example.sistema_academico.models.MeproPKModel;

import java.util.List;

@Repository
public interface MeproRepo extends JpaRepository<MeproModel, MeproPKModel> {

  List<MeproModel> findByCodm(Integer codm);

  List<MeproModel> findByCodp(Integer codp);

  boolean existsByCodmAndCodp(Integer codm, Integer codp);

  void deleteByCodm(Integer codm);

  void deleteByCodp(Integer codp);

  @Query("SELECT p FROM ProcesosModel p WHERE p.codp NOT IN " +
      "(SELECT m.codp FROM MeproModel m WHERE m.codm = :codm) " +
      "AND p.estado = 1")
  List<Object[]> findProcesosNoAsignadosPorMenu(@Param("codm") Integer codm);

  @Query("SELECT p FROM ProcesosModel p WHERE p.codp IN " +
      "(SELECT m.codp FROM MeproModel m WHERE m.codm = :codm)")
  List<Object[]> findProcesosAsignadosPorMenu(@Param("codm") Integer codm);
}