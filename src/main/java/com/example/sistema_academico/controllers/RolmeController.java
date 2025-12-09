package com.example.sistema_academico.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.sistema_academico.models.RolmeModel;
import com.example.sistema_academico.models.RolmePKModel;
import com.example.sistema_academico.repositories.RolmeRepo;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/rolme")
public class RolmeController {

  @Autowired
  private RolmeRepo rolmeRepo;

  /**
   * GET: Lista todas las relaciones rol-menú
   * 
   * @return Lista completa de ROLME
   */
  @GetMapping
  public ResponseEntity<List<RolmeModel>> listarTodos() {
    System.out.println("===== [GET] Listando todas las relaciones ROLME =====");
    List<RolmeModel> relaciones = rolmeRepo.findAll();
    return ResponseEntity.ok(relaciones);
  }

  /**
   * GET: Obtiene todos los menús asignados a un rol específico
   * 
   * @param codr Código del rol
   * @return Lista de menús asignados al rol
   */
  @GetMapping("/rol/{codr}")
  public ResponseEntity<List<RolmeModel>> obtenerMenusPorRol(@PathVariable Integer codr) {
    System.out.println("===== [GET] Obteniendo menús del rol: " + codr + " =====");
    List<RolmeModel> menus = rolmeRepo.findByCodr(codr);
    return ResponseEntity.ok(menus);
  }

  /**
   * GET: Obtiene todos los roles que tienen acceso a un menú específico
   * 
   * @param codm Código del menú
   * @return Lista de roles que tienen acceso al menú
   */
  @GetMapping("/menu/{codm}")
  public ResponseEntity<List<RolmeModel>> obtenerRolesPorMenu(@PathVariable Integer codm) {
    System.out.println("===== [GET] Obteniendo roles del menú: " + codm + " =====");
    List<RolmeModel> roles = rolmeRepo.findByCodm(codm);
    return ResponseEntity.ok(roles);
  }

  /**
   * POST: Asigna un menú a un rol (crea la relación)
   * 
   * @param rolme Objeto con codr y codm
   * @return La relación creada
   */
  @PostMapping
  public ResponseEntity<?> asignarMenuARol(@RequestBody RolmeModel rolme) {
    System.out.println("===== [POST] Asignando menú " + rolme.getCodm() +
        " al rol " + rolme.getCodr() + " =====");

    try {
      // Verificar si ya existe la relación
      if (rolmeRepo.existsByCodrAndCodm(rolme.getCodr(), rolme.getCodm())) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
            Map.of(
                "message", "El menú ya está asignado a este rol",
                "error", "CONFLICT",
                "status", 409));
      }

      RolmeModel guardado = rolmeRepo.save(rolme);
      System.out.println("✅ Menú asignado exitosamente");
      return ResponseEntity.status(HttpStatus.CREATED).body(guardado);

    } catch (Exception e) {
      System.err.println("❌ Error al asignar menú: " + e.getMessage());
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
          Map.of(
              "message", "Error al asignar menú: " + e.getMessage(),
              "error", "INTERNAL_SERVER_ERROR",
              "status", 500));
    }
  }

  /**
   * DELETE: Elimina la asignación de un menú a un rol
   * 
   * @param codr Código del rol
   * @param codm Código del menú
   * @return Mensaje de confirmación
   */
  @DeleteMapping("/{codr}/{codm}")
  public ResponseEntity<?> eliminarAsignacion(@PathVariable Integer codr,
      @PathVariable Integer codm) {
    System.out.println("===== [DELETE] Eliminando menú " + codm +
        " del rol " + codr + " =====");

    try {
      RolmePKModel pk = new RolmePKModel(codr, codm);

      if (!rolmeRepo.existsById(pk)) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
            Map.of(
                "message", "La relación no existe",
                "error", "NOT_FOUND",
                "status", 404));
      }

      rolmeRepo.deleteById(pk);
      System.out.println("✅ Asignación eliminada exitosamente");
      return ResponseEntity.ok(
          Map.of(
              "message", "Menú desasignado del rol correctamente",
              "status", 200));

    } catch (Exception e) {
      System.err.println("❌ Error al eliminar asignación: " + e.getMessage());
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
          Map.of(
              "message", "Error al eliminar asignación: " + e.getMessage(),
              "error", "INTERNAL_SERVER_ERROR",
              "status", 500));
    }
  }

  /**
   * DELETE: Elimina todas las asignaciones de un rol específico
   * 
   * @param codr Código del rol
   * @return Mensaje de confirmación
   */
  @DeleteMapping("/rol/{codr}")
  public ResponseEntity<?> eliminarTodosMenusPorRol(@PathVariable Integer codr) {
    System.out.println("===== [DELETE] Eliminando todos los menús del rol: " + codr + " =====");

    try {
      rolmeRepo.deleteByCodr(codr);
      System.out.println("✅ Todos los menús eliminados del rol");
      return ResponseEntity.ok(
          Map.of(
              "message", "Todos los menús del rol fueron eliminados",
              "status", 200));

    } catch (Exception e) {
      System.err.println("❌ Error al eliminar menús: " + e.getMessage());
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
          Map.of(
              "message", "Error al eliminar menús: " + e.getMessage(),
              "error", "INTERNAL_SERVER_ERROR",
              "status", 500));
    }
  }

  /**
   * PUT: Actualiza masivamente las asignaciones de un rol
   * Útil para la pantalla B8 donde se seleccionan múltiples menús con checkboxes
   * 
   * @param codr  Código del rol
   * @param menus Lista de códigos de menús a asignar
   * @return Mensaje de confirmación
   */
  @PutMapping("/rol/{codr}/actualizar")
  public ResponseEntity<?> actualizarMenusDeRol(@PathVariable Integer codr,
      @RequestBody List<Integer> menus) {
    System.out.println("===== [PUT] Actualizando menús del rol: " + codr + " =====");

    try {
      // Primero eliminar todas las asignaciones actuales del rol
      rolmeRepo.deleteByCodr(codr);

      // Luego agregar las nuevas asignaciones
      for (Integer codm : menus) {
        RolmeModel rolme = new RolmeModel(codr, codm);
        rolmeRepo.save(rolme);
      }

      System.out.println("✅ Menús del rol actualizados exitosamente");
      return ResponseEntity.ok(
          Map.of(
              "message", "Menús del rol actualizados correctamente",
              "status", 200,
              "menusAsignados", menus.size()));

    } catch (Exception e) {
      System.err.println("❌ Error al actualizar menús: " + e.getMessage());
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
          Map.of(
              "message", "Error al actualizar menús: " + e.getMessage(),
              "error", "INTERNAL_SERVER_ERROR",
              "status", 500));
    }
  }
}