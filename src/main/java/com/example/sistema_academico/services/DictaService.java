package com.example.sistema_academico.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sistema_academico.models.DictaModel;
import com.example.sistema_academico.models.DictaPKModel;
import com.example.sistema_academico.repositories.DictaRepo;

@Service
public class DictaService {

  @Autowired
  private DictaRepo repository;

  public List<DictaModel> listar() {
    return repository.findAll();
  }

  public DictaModel guardar(DictaModel dicta) {
    return repository.save(dicta);
  }

  public DictaModel obtenerPorId(DictaPKModel id) {
    return repository.findById(id).orElse(null);
  }

  public void eliminar(DictaPKModel id) {
    repository.deleteById(id);
  }
}
