package com.example.sistema_academico.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sistema_academico.models.ItemsModel;
import com.example.sistema_academico.repositories.ItemsRepo;

import java.util.List;

@Service
public class ItemsService {

  @Autowired
  private final ItemsRepo repo;

  public ItemsService(ItemsRepo repo) {
    this.repo = repo;
  }

  public List<ItemsModel> listar() {
    return repo.findAll();
  }

  public List<ItemsModel> listarActivos() {
    return repo.findByEstado(1);
  }

  public ItemsModel crear(ItemsModel item) {
    return repo.save(item);
  }

  public ItemsModel actualizar(Integer codi, ItemsModel item) {
    item.setCodi(codi);
    return repo.save(item);
  }

  public void eliminarLogico(Integer codi) {
    ItemsModel item = repo.findById(codi).orElse(null);
    if (item != null) {
      item.setEstado(0);
      repo.save(item);
    }
  }

  public void eliminarFisico(Integer codi) {
    repo.deleteById(codi);
  }
}
