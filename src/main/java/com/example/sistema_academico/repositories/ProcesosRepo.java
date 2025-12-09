package com.example.sistema_academico.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.sistema_academico.models.ProcesosModel;

public interface ProcesosRepo extends JpaRepository<ProcesosModel, Integer> {

}
