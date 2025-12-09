package com.example.sistema_academico.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.sistema_academico.models.ItematModel;
import com.example.sistema_academico.services.ItematService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/itemat")
@CrossOrigin("*")
public class ItematController {

  @Autowired
  private final ItematService service;

  public ItematController(ItematService service) {
    this.service = service;
  }

  @GetMapping
  public List<ItematModel> listar() {
    return service.listar();
  }

  @GetMapping("/activos")
  public List<ItematModel> listarActivos() {
    return service.listarActivos();
  }

  @PostMapping
  public ResponseEntity<?> crear(@RequestBody ItematModel itemat) {
    service.crear(itemat);
    return ResponseEntity.ok(Map.of("message", "Item asignado a materia correctamente"));
  }

  @PutMapping("/{codimat}")
  public ResponseEntity<?> actualizar(@PathVariable Integer codimat, @RequestBody ItematModel itemat) {
    service.actualizar(codimat, itemat);
    return ResponseEntity.ok(Map.of("message", "Item actualizado correctamente"));
  }

  @PutMapping("/eliminar/{codimat}")
  public ResponseEntity<?> eliminarLogico(@PathVariable Integer codimat) {
    service.eliminarLogico(codimat);
    return ResponseEntity.ok(Map.of("message", "Item deshabilitado"));
  }

  @DeleteMapping("/{codimat}")
  public ResponseEntity<?> eliminarFisico(@PathVariable Integer codimat) {
    service.eliminarFisico(codimat);
    return ResponseEntity.ok(Map.of("message", "Item eliminado definitivamente"));
  }
}
