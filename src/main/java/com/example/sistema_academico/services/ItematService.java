package com.example.sistema_academico.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sistema_academico.models.ItematModel;
import com.example.sistema_academico.repositories.ItematRepo;

import java.util.List;

@Service
public class ItematService {

  @Autowired
  private final ItematRepo repo;

  public ItematService(ItematRepo repo) {
    this.repo = repo;
  }

  public List<ItematModel> listar() {
    return repo.findAll();
  }

  public List<ItematModel> listarActivos() {
    return repo.findByEstado(1);
  }

  public ItematModel crear(ItematModel itemat) {
    return repo.save(itemat);
  }

  public ItematModel actualizar(Integer codimat, ItematModel itemat) {
    itemat.setCodimat(codimat);
    return repo.save(itemat);
  }

  public void eliminarLogico(Integer codimat) {
    ItematModel i = repo.findById(codimat).orElse(null);
    if (i != null) {
      i.setEstado(0);
      repo.save(i);
    }
  }

  public void eliminarFisico(Integer codimat) {
    repo.deleteById(codimat);
  }
}
