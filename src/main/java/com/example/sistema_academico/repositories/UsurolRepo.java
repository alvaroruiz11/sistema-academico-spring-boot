package com.example.sistema_academico.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.sistema_academico.models.UsurolModel;
import com.example.sistema_academico.models.UsurolPKModel;

import java.util.List;

@Repository
public interface UsurolRepo extends JpaRepository<UsurolModel, UsurolPKModel> {

  List<UsurolModel> findByLogin(String login);

  List<UsurolModel> findByCodr(Integer codr);

  void deleteByLogin(String login);

  void deleteByLoginAndCodr(String login, Integer codr);
}
