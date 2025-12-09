package com.example.sistema_academico.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sistema_academico.models.MateriaModel;
import com.example.sistema_academico.repositories.MateriaRepo;

@Service
public class MateriaService {

  @Autowired
  private MateriaRepo repository;

  public List<MateriaModel> listar() {
    return repository.findAll();
  }

  public MateriaModel guardar(MateriaModel materia) {
    return repository.save(materia);
  }

  public MateriaModel obtenerPorId(Integer id) {
    return repository.findById(id).orElse(null);
  }

  public void eliminar(Integer id) {
    repository.deleteById(id);
  }
}
