package com.example.sistema_academico.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sistema_academico.models.MapaModel;
import com.example.sistema_academico.repositories.MapaRepo;

import java.util.List;

@Service
public class MapaService {

  @Autowired
  private final MapaRepo repo;

  public MapaService(MapaRepo repo) {
    this.repo = repo;
  }

  public List<MapaModel> listar() {
    return repo.findAll();
  }

  public List<MapaModel> listarActivos() {
    return repo.findByEstado(1);
  }

  public MapaModel crear(MapaModel mapa) {
    return repo.save(mapa);
  }

  public MapaModel actualizar(Integer codpar, MapaModel mapa) {
    mapa.setCodpar(codpar);
    return repo.save(mapa);
  }

  public void eliminarLogico(Integer codpar) {
    MapaModel m = repo.findById(codpar).orElse(null);
    if (m != null) {
      m.setEstado(0);
      repo.save(m);
    }
  }

  public void eliminarFisico(Integer codpar) {
    repo.deleteById(codpar);
  }
}
