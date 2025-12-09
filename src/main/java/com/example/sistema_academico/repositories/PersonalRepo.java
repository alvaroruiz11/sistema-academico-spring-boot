package com.example.sistema_academico.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.sistema_academico.models.PersonalModel;

public interface PersonalRepo extends JpaRepository<PersonalModel, Integer> {

}
