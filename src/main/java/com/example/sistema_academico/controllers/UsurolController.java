package com.example.sistema_academico.controllers;

import com.example.sistema_academico.models.UsurolModel;
import com.example.sistema_academico.models.UsurolPKModel;
import com.example.sistema_academico.repositories.UsurolRepo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/usurol")
@CrossOrigin("*")
public class UsurolController {

  private final UsurolRepo usurolRepo;

  public UsurolController(UsurolRepo usurolRepo) {
    this.usurolRepo = usurolRepo;
  }

  // LISTAR TODO
  @GetMapping
  public List<UsurolModel> listar() {
    return usurolRepo.findAll();
  }

  // ROLES DE UN USUARIO (login)
  @GetMapping("/usuario/{login}")
  public List<UsurolModel> getRolesDeUsuario(@PathVariable String login) {
    return usurolRepo.findByLogin(login);
  }

  // USUARIOS CON UN ROL
  @GetMapping("/rol/{codr}")
  public List<UsurolModel> getUsuariosPorRol(@PathVariable Integer codr) {
    return usurolRepo.findByCodr(codr);
  }

  // ASIGNAR ROL A UN USUARIO
  @PostMapping
  public ResponseEntity<?> asignarRol(@RequestBody Map<String, Object> body) {
    String login = (String) body.get("login");
    Integer codr = (Integer) body.get("codr");

    UsurolPKModel pk = new UsurolPKModel(login, codr);

    if (usurolRepo.existsById(pk)) {
      return ResponseEntity.badRequest().body(Map.of("message", "La relación ya existe"));
    }

    usurolRepo.save(new UsurolModel(login, codr));
    return ResponseEntity.ok(Map.of("message", "Rol asignado correctamente"));
  }

  // ELIMINAR UNA ASIGNACIÓN
  @DeleteMapping("/{login}/{codr}")
  public ResponseEntity<?> eliminar(@PathVariable String login, @PathVariable Integer codr) {
    usurolRepo.deleteByLoginAndCodr(login, codr);
    return ResponseEntity.ok(Map.of("message", "Asignación eliminada"));
  }

  // ELIMINAR TODOS LOS ROLES DE UN USUARIO
  @DeleteMapping("/usuario/{login}")
  public ResponseEntity<?> eliminarTodos(@PathVariable String login) {
    usurolRepo.deleteByLogin(login);
    return ResponseEntity.ok(Map.of("message", "Todos los roles eliminados del usuario"));
  }

  // ACTUALIZACIÓN MASIVA
  @PutMapping("/usuario/{login}/actualizar")
  public ResponseEntity<?> actualizarRoles(
      @PathVariable String login,
      @RequestBody List<Integer> rolesSeleccionados) {

    usurolRepo.deleteByLogin(login);

    for (Integer codr : rolesSeleccionados) {
      usurolRepo.save(new UsurolModel(login, codr));
    }

    return ResponseEntity.ok(Map.of("message", "Roles actualizados correctamente"));
  }
}
