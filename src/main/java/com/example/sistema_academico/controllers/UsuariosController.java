package com.example.sistema_academico.controllers;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.sistema_academico.dto.PasswordUpdateRequestDto;
import com.example.sistema_academico.models.DatosModel;
import com.example.sistema_academico.models.PersonalModel;
import com.example.sistema_academico.models.UsuarioModel;
import com.example.sistema_academico.repositories.UsuariosRepo;
import com.example.sistema_academico.services.UsuariosService;

@RestController
@RequestMapping("/api/usuarios")
public class UsuariosController {

  @Autowired
  private UsuariosRepo usuariosRepo;

  @Autowired
  private UsuariosService usuariosService;

  @GetMapping
  public ResponseEntity<List<UsuarioModel>> listarUsuarios() {
    List<UsuarioModel> usuarios = usuariosRepo.findAll();
    return ResponseEntity.ok(usuarios);
  }

  @GetMapping("/get/paginado")
  public ResponseEntity<Page<UsuarioModel>> getAllUsuarioPaginado(
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "4") int size,
      @RequestParam(defaultValue = "login") String sortBy,
      @RequestParam(defaultValue = "asc") String sortDir) {

    System.out.println("===== [GET PAGINADO] page=" + page + ", size=" + size + " =====");

    Pageable pageable = PageRequest.of(
        page,
        size,
        sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending());

    Page<UsuarioModel> usuarios = usuariosService.getUsuarioPaginados(pageable);
    return ResponseEntity.ok(usuarios);
  }

  // POST: Crear usuario
  @PostMapping("/create")
  public ResponseEntity<?> crearUsuario(@RequestBody UsuarioModel nuevoUsuario) {
    System.out.println("===== [POST] Creando nuevo usuario =====");
    System.out.println("Login: " + nuevoUsuario.getLogin());
    System.out.println("Estado: " + nuevoUsuario.getEstado());

    PersonalModel personal = nuevoUsuario.getPersonal();

    if (personal != null) {
      System.out.println("Personal: " + personal.getNombre() + " " + personal.getAp());
      personal.setUsuarios(nuevoUsuario);

      DatosModel datos = personal.getDatos();
      if (datos != null) {
        System.out.println("Cédula: " + datos.getCedula());
        datos.setPersonal(personal);
      }
    }

    try {
      UsuarioModel usuarioGuardado = usuariosRepo.save(nuevoUsuario);
      System.out.println("✅ Usuario creado exitosamente: " + usuarioGuardado.getLogin());
      return ResponseEntity.status(HttpStatus.CREATED).body(usuarioGuardado);

    } catch (DataIntegrityViolationException e) {
      System.err.println("❌ Error de integridad de datos: " + e.getMessage());

      // Devolver JSON en lugar de String
      return ResponseEntity.status(HttpStatus.CONFLICT).body(
          Map.of(
              "message", "Ya existe un usuario con ese login o cédula",
              "error", "CONFLICT",
              "status", 409));

    } catch (Exception e) {
      System.err.println("❌ Error al crear usuario: " + e.getMessage());
      e.printStackTrace();

      // Devolver JSON en lugar de String
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
          Map.of(
              "message", "Error interno al crear usuario: " + e.getMessage(),
              "error", "INTERNAL_SERVER_ERROR",
              "status", 500));
    }
  }

  // PUT: Actualizar usuario
  @PutMapping("/{login}")
  public ResponseEntity<?> actualizarUsuario(
      @RequestBody UsuarioModel usuario,
      @PathVariable String login) {

    if (!usuariosRepo.existsById(login)) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
          Map.of(
              "message", "Usuario no encontrado",
              "error", "NOT_FOUND",
              "status", 404));
    }

    usuario.setLogin(login);
    UsuarioModel actualizado = usuariosRepo.save(usuario);
    return ResponseEntity.ok(actualizado);
  }

  @PutMapping("/password/{login}")
  public ResponseEntity<?> modificarPassword(
      @RequestBody PasswordUpdateRequestDto request,
      @PathVariable String login) {

    System.out.println("===== [PUT PASSWORD] Modificando contraseña de: " + login + " =====");

    Optional<UsuarioModel> usuarioOpt = usuariosRepo.findById(login);

    if (usuarioOpt.isEmpty()) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
          Map.of(
              "message", "Usuario no encontrado",
              "error", "NOT_FOUND",
              "status", 404));
    }

    UsuarioModel usuario = usuarioOpt.get();

    String rawPassword = request.getNewPassword();
    if (rawPassword == null || rawPassword.trim().isEmpty()) {
      return ResponseEntity.badRequest().body(
          Map.of(
              "message", "La nueva contraseña no puede estar vacía",
              "error", "BAD_REQUEST",
              "status", 400));
    }

    usuario.setPassword(rawPassword);
    usuariosRepo.save(usuario);

    System.out.println("✅ Contraseña actualizada para: " + login);
    return ResponseEntity.ok(
        Map.of(
            "message", "Contraseña actualizada correctamente",
            "status", 200));
  }

}
