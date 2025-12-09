package com.example.sistema_academico.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.sistema_academico.models.MateriaModel;
import com.example.sistema_academico.services.MateriaService;

@RestController
@RequestMapping("/api/materias")
public class MateriaController {

  @Autowired
  private MateriaService service;

  @GetMapping
  public List<MateriaModel> listar() {
    return service.listar();
  }

  @PostMapping
  public MateriaModel guardar(@RequestBody MateriaModel materia) {
    return service.guardar(materia);
  }

  @GetMapping("/{id}")
  public MateriaModel obtener(@PathVariable Integer id) {
    return service.obtenerPorId(id);
  }

  @DeleteMapping("/{id}")
  public void eliminar(@PathVariable Integer id) {
    service.eliminar(id);
  }
}
