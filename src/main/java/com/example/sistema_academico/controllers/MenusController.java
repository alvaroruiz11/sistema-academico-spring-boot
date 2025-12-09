package com.example.sistema_academico.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.sistema_academico.models.MenusModel;
import com.example.sistema_academico.repositories.MenusRepo;

@RestController
@RequestMapping("/api/menus")
public class MenusController {

  @Autowired
  public MenusRepo menusRepo;

  // GET listar todos
  @GetMapping
  public List<MenusModel> ListaDeMenu() {
    return menusRepo.findAll();
  }

  // POST guardar un nuevo registro
  @PostMapping
  public void GuardarMenu(@RequestBody MenusModel menu) {
    menusRepo.save(menu);
  }

  // DELETE eliminar por clave primaria
  @DeleteMapping("/{codm}")
  public void EliminarMenu(@PathVariable Integer codm) {
    menusRepo.deleteById(codm);
  }

  // PUT actualizar un registro existente
  @PutMapping("/{codm}")
  public void ActualizarMenu(@RequestBody MenusModel menu, @PathVariable int codm) {
    menu.setCodm(codm);
    menusRepo.save(menu);
  }
}
