package com.example.sistema_academico.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.sistema_academico.models.MapaModel;
import com.example.sistema_academico.services.MapaService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/mapa")
@CrossOrigin("*")
public class MapaController {

  @Autowired
  private final MapaService service;

  public MapaController(MapaService service) {
    this.service = service;
  }

  @GetMapping
  public List<MapaModel> listar() {
    return service.listar();
  }

  @GetMapping("/activos")
  public List<MapaModel> listarActivos() {
    return service.listarActivos();
  }

  @PostMapping
  public ResponseEntity<?> crear(@RequestBody MapaModel mapa) {
    service.crear(mapa);
    return ResponseEntity.ok(Map.of("message", "Mapa creado correctamente"));
  }

  @PutMapping("/{codpar}")
  public ResponseEntity<?> actualizar(@PathVariable Integer codpar, @RequestBody MapaModel mapa) {
    service.actualizar(codpar, mapa);
    return ResponseEntity.ok(Map.of("message", "Mapa actualizado correctamente"));
  }

  @PutMapping("/eliminar/{codpar}")
  public ResponseEntity<?> eliminarLogico(@PathVariable Integer codpar) {
    service.eliminarLogico(codpar);
    return ResponseEntity.ok(Map.of("message", "Mapa deshabilitado"));
  }

  @DeleteMapping("/{codpar}")
  public ResponseEntity<?> eliminarFisico(@PathVariable Integer codpar) {
    service.eliminarFisico(codpar);
    return ResponseEntity.ok(Map.of("message", "Mapa eliminado definitivamente"));
  }
}
