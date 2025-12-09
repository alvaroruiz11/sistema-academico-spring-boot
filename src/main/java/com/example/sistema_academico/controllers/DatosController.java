package com.example.sistema_academico.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.sistema_academico.models.DatosModel;
import com.example.sistema_academico.models.DatosPKModel;
import com.example.sistema_academico.repositories.DatosRepo;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/datos")
public class DatosController {

  @Autowired
  private DatosRepo datosRepo;

  // GET: Listar todos
  @GetMapping
  public List<DatosModel> listarDatos() {
    return datosRepo.findAll();
  }

  // POST: Guardar nuevo registro
  // El cuerpo del request debe incluir el objeto 'id' con 'codp' y 'cedula'.
  @PostMapping
  public DatosModel guardarDatos(@RequestBody DatosModel datos) {
    return datosRepo.save(datos);
  }

  // GET: Obtener por clave compuesta (codp y cedula)
  @GetMapping("/{codp}/{cedula}")
  public ResponseEntity<DatosModel> obtenerPorCodpYCedula(
      @PathVariable Integer codp, @PathVariable String cedula) {

    DatosPKModel pk = new DatosPKModel(codp, cedula);
    Optional<DatosModel> datos = datosRepo.findById(pk);

    return datos.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  // DELETE: Eliminar por clave compuesta (codp y cedula)
  @DeleteMapping("/{codp}/{cedula}")
  public void eliminarDatos(
      @PathVariable Integer codp, @PathVariable String cedula) {

    DatosPKModel pk = new DatosPKModel(codp, cedula);
    datosRepo.deleteById(pk);
  }
}