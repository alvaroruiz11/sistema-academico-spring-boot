package com.example.sistema_academico.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.sistema_academico.models.ParaleloModel;
import com.example.sistema_academico.services.ParaleloService;

@RestController
@RequestMapping("/api/paralelos")
public class ParaleloController {

  @Autowired
  private ParaleloService service;

  @GetMapping
  public List<ParaleloModel> listar() {
    return service.listar();
  }

  @PostMapping
  public ParaleloModel guardar(@RequestBody ParaleloModel paralelo) {
    return service.guardar(paralelo);
  }

  @GetMapping("/{id}")
  public ParaleloModel obtener(@PathVariable Integer id) {
    return service.obtenerPorId(id);
  }

  @DeleteMapping("/{id}")
  public void eliminar(@PathVariable Integer id) {
    service.eliminar(id);
  }
}
