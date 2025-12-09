package com.example.sistema_academico.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sistema_academico.models.ParaleloModel;
import com.example.sistema_academico.repositories.ParaleloRepo;

@Service
public class ParaleloService {

  @Autowired
  private ParaleloRepo repository;

  public List<ParaleloModel> listar() {
    return repository.findAll();
  }

  public ParaleloModel guardar(ParaleloModel paralelo) {
    return repository.save(paralelo);
  }

  public ParaleloModel obtenerPorId(Integer id) {
    return repository.findById(id).orElse(null);
  }

  public void eliminar(Integer id) {
    repository.deleteById(id);
  }
}
