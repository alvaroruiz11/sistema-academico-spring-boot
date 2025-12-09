package com.example.sistema_academico.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.sistema_academico.models.NivelesModel;
import com.example.sistema_academico.services.NivelesService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/niveles")
@CrossOrigin("*")
public class NivelesController {

  @Autowired
  private final NivelesService service;

  public NivelesController(NivelesService service) {
    this.service = service;
  }

  // LISTAR TODO
  @GetMapping
  public List<NivelesModel> listar() {
    return service.listar();
  }

  // LISTAR SOLO ACTIVOS
  @GetMapping("/activos")
  public List<NivelesModel> listarActivos() {
    return service.listarActivos();
  }

  // CREAR
  @PostMapping
  public ResponseEntity<?> crear(@RequestBody NivelesModel nivel) {
    service.crear(nivel);
    return ResponseEntity.ok(Map.of("message", "Nivel creado correctamente"));
  }

  // ACTUALIZAR
  @PutMapping("/{codn}")
  public ResponseEntity<?> actualizar(
      @PathVariable Integer codn,
      @RequestBody NivelesModel nivel) {

    service.actualizar(codn, nivel);
    return ResponseEntity.ok(Map.of("message", "Nivel actualizado correctamente"));
  }

  // ELIMINACIÓN LÓGICA
  @PutMapping("/eliminar/{codn}")
  public ResponseEntity<?> eliminarLogico(@PathVariable Integer codn) {
    service.eliminarLogico(codn);
    return ResponseEntity.ok(Map.of("message", "Nivel deshabilitado"));
  }

  // ELIMINACIÓN FÍSICA
  @DeleteMapping("/{codn}")
  public ResponseEntity<?> eliminar(@PathVariable Integer codn) {
    service.eliminarFisico(codn);
    return ResponseEntity.ok(Map.of("message", "Nivel eliminado definitivamente"));
  }
}
