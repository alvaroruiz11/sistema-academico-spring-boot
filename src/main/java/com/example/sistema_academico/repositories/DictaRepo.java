package com.example.sistema_academico.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.sistema_academico.models.DictaModel;
import com.example.sistema_academico.models.DictaPKModel;

public interface DictaRepo extends JpaRepository<DictaModel, DictaPKModel> {
}
