package com.example.sistema_academico.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.sistema_academico.models.ProcesosModel;
import com.example.sistema_academico.repositories.ProcesosRepo;



@RestController
@RequestMapping("/api/procesos")
public class ProcesosController {

  @Autowired
  private ProcesosRepo procesosRepo;

  @GetMapping
  public List<ProcesosModel> ListarProcesos() {
    return procesosRepo.findAll();
  }

  // POST
  @PostMapping
  public void GuardarProceso(@RequestBody ProcesosModel proceso) {
    procesosRepo.save(proceso);
  }

  // DELETE
  @DeleteMapping("/{codp}")
  public void EliminarProceso(@PathVariable int codp) {
    procesosRepo.deleteById(codp);
  }

  // PUT
  @PutMapping("/{codp}")
  public void ActualizarProceso(@RequestBody ProcesosModel proceso, @PathVariable int codp) {
    proceso.setCodp(codp);
    procesosRepo.save(proceso);
  }
}
