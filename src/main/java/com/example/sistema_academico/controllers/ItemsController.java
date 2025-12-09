package com.example.sistema_academico.controllers;

import com.example.sistema_academico.models.ItemsModel;
import com.example.sistema_academico.services.ItemsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/items")
@CrossOrigin("*")
public class ItemsController {

  @Autowired
  private final ItemsService service;

  public ItemsController(ItemsService service) {
    this.service = service;
  }

  @GetMapping
  public List<ItemsModel> listar() {
    return service.listar();
  }

  @GetMapping("/activos")
  public List<ItemsModel> listarActivos() {
    return service.listarActivos();
  }

  @PostMapping
  public ResponseEntity<?> crear(@RequestBody ItemsModel item) {
    service.crear(item);
    return ResponseEntity.ok(Map.of("message", "Item creado correctamente"));
  }

  @PutMapping("/{codi}")
  public ResponseEntity<?> actualizar(@PathVariable Integer codi, @RequestBody ItemsModel item) {
    service.actualizar(codi, item);
    return ResponseEntity.ok(Map.of("message", "Item actualizado correctamente"));
  }

  @PutMapping("/eliminar/{codi}")
  public ResponseEntity<?> eliminarLogico(@PathVariable Integer codi) {
    service.eliminarLogico(codi);
    return ResponseEntity.ok(Map.of("message", "Item deshabilitado"));
  }

  @DeleteMapping("/{codi}")
  public ResponseEntity<?> eliminarFisico(@PathVariable Integer codi) {
    service.eliminarFisico(codi);
    return ResponseEntity.ok(Map.of("message", "Item eliminado definitivamente"));
  }
}
