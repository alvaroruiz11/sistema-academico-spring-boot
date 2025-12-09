package com.example.sistema_academico.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.sistema_academico.models.MeproModel;
import com.example.sistema_academico.models.MeproPKModel;
import com.example.sistema_academico.repositories.MeproRepo;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/mepro")
public class MeproController {

  @Autowired
  private MeproRepo meproRepo;

  @GetMapping
  public ResponseEntity<List<MeproModel>> listarTodos() {
    System.out.println("===== [GET] Listando todas las relaciones MEPRO =====");
    List<MeproModel> relaciones = meproRepo.findAll();
    return ResponseEntity.ok(relaciones);
  }

  @GetMapping("/menu/{codm}")
  public ResponseEntity<List<MeproModel>> obtenerProcesosPorMenu(@PathVariable Integer codm) {
    System.out.println("===== [GET] Obteniendo procesos del menú: " + codm + " =====");
    List<MeproModel> procesos = meproRepo.findByCodm(codm);
    return ResponseEntity.ok(procesos);
  }

  @GetMapping("/proceso/{codp}")
  public ResponseEntity<List<MeproModel>> obtenerMenusPorProceso(@PathVariable Integer codp) {
    System.out.println("===== [GET] Obteniendo menús del proceso: " + codp + " =====");
    List<MeproModel> menus = meproRepo.findByCodp(codp);
    return ResponseEntity.ok(menus);
  }

  @PostMapping
  public ResponseEntity<?> asignarProcesoAMenu(@RequestBody MeproModel mepro) {
    System.out.println("===== [POST] Asignando proceso " + mepro.getCodp() +
        " al menú " + mepro.getCodm() + " =====");

    try {
      // Verificar si ya existe la relación
      if (meproRepo.existsByCodmAndCodp(mepro.getCodm(), mepro.getCodp())) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
            Map.of(
                "message", "El proceso ya está asignado a este menú",
                "error", "CONFLICT",
                "status", 409));
      }

      MeproModel guardado = meproRepo.save(mepro);
      System.out.println("✅ Proceso asignado exitosamente");
      return ResponseEntity.status(HttpStatus.CREATED).body(guardado);

    } catch (Exception e) {
      System.err.println("❌ Error al asignar proceso: " + e.getMessage());
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
          Map.of(
              "message", "Error al asignar proceso: " + e.getMessage(),
              "error", "INTERNAL_SERVER_ERROR",
              "status", 500));
    }
  }

  @DeleteMapping("/{codm}/{codp}")
  public ResponseEntity<?> eliminarAsignacion(@PathVariable Integer codm,
      @PathVariable Integer codp) {
    System.out.println("===== [DELETE] Eliminando proceso " + codp +
        " del menú " + codm + " =====");

    try {
      MeproPKModel pk = new MeproPKModel(codm, codp);

      if (!meproRepo.existsById(pk)) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
            Map.of(
                "message", "La relación no existe",
                "error", "NOT_FOUND",
                "status", 404));
      }

      meproRepo.deleteById(pk);
      System.out.println("✅ Asignación eliminada exitosamente");
      return ResponseEntity.ok(
          Map.of(
              "message", "Proceso desasignado del menú correctamente",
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

  @DeleteMapping("/menu/{codm}")
  public ResponseEntity<?> eliminarTodosProcesosPorMenu(@PathVariable Integer codm) {
    System.out.println("===== [DELETE] Eliminando todos los procesos del menú: " + codm + " =====");

    try {
      meproRepo.deleteByCodm(codm);
      System.out.println("✅ Todos los procesos eliminados del menú");
      return ResponseEntity.ok(
          Map.of(
              "message", "Todos los procesos del menú fueron eliminados",
              "status", 200));

    } catch (Exception e) {
      System.err.println("❌ Error al eliminar procesos: " + e.getMessage());
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
          Map.of(
              "message", "Error al eliminar procesos: " + e.getMessage(),
              "error", "INTERNAL_SERVER_ERROR",
              "status", 500));
    }
  }

  @PutMapping("/menu/{codm}/actualizar")
  public ResponseEntity<?> actualizarProcesosDeMenu(@PathVariable Integer codm,
      @RequestBody List<Integer> procesos) {
    System.out.println("===== [PUT] Actualizando procesos del menú: " + codm + " =====");

    try {
      // Primero eliminar todas las asignaciones actuales del menú
      meproRepo.deleteByCodm(codm);

      // Luego agregar las nuevas asignaciones
      for (Integer codp : procesos) {
        MeproModel mepro = new MeproModel(codm, codp);
        meproRepo.save(mepro);
      }

      System.out.println("✅ Procesos del menú actualizados exitosamente");
      return ResponseEntity.ok(
          Map.of(
              "message", "Procesos del menú actualizados correctamente",
              "status", 200,
              "procesosAsignados", procesos.size()));

    } catch (Exception e) {
      System.err.println("❌ Error al actualizar procesos: " + e.getMessage());
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
          Map.of(
              "message", "Error al actualizar procesos: " + e.getMessage(),
              "error", "INTERNAL_SERVER_ERROR",
              "status", 500));
    }
  }
}