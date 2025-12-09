package com.example.sistema_academico.services;

import org.springframework.stereotype.Service;

import com.example.sistema_academico.models.NivelesModel;
import com.example.sistema_academico.repositories.NivelesRepo;

import java.util.List;

@Service
public class NivelesService {

  private final NivelesRepo repo;

  public NivelesService(NivelesRepo repo) {
    this.repo = repo;
  }

  public List<NivelesModel> listar() {
    return repo.findAll();
  }

  public List<NivelesModel> listarActivos() {
    return repo.findByEstado(1);
  }

  public NivelesModel crear(NivelesModel nivel) {
    return repo.save(nivel);
  }

  public NivelesModel actualizar(Integer codn, NivelesModel nivel) {
    nivel.setCodn(codn);
    return repo.save(nivel);
  }

  public void eliminarLogico(Integer codn) {
    NivelesModel nivel = repo.findById(codn).orElse(null);
    if (nivel != null) {
      nivel.setEstado(0);
      repo.save(nivel);
    }
  }

  public void eliminarFisico(Integer codn) {
    repo.deleteById(codn);
  }
}
