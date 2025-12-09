package com.example.sistema_academico.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.sistema_academico.models.DatosModel;
import com.example.sistema_academico.models.DatosPKModel;

@Repository
// Usa 'DatosPK' porque es el tipo de la clave compuesta
public interface DatosRepo extends JpaRepository<DatosModel, DatosPKModel> {
}