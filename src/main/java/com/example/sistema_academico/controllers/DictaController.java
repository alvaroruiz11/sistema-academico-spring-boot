package com.example.sistema_academico.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.sistema_academico.models.DictaModel;
import com.example.sistema_academico.models.DictaPKModel;
import com.example.sistema_academico.services.DictaService;

@RestController
@RequestMapping("/api/dicta")
public class DictaController {

  @Autowired
  private DictaService service;

  @GetMapping
  public List<DictaModel> listar() {
    return service.listar();
  }

  @PostMapping
  public DictaModel guardar(@RequestBody DictaModel dicta) {
    return service.guardar(dicta);
  }

  @GetMapping("/{codpar}/{codp}/{codimat}/{gestion}")
  public DictaModel obtener(@PathVariable Integer codpar,
      @PathVariable Integer codp,
      @PathVariable Integer codimat,
      @PathVariable String gestion) {
    DictaPKModel id = new DictaPKModel();
    id.setParalelo(codpar);
    id.setDocente(codp);
    id.setMateria(codimat);
    id.setGestion(gestion);
    return service.obtenerPorId(id);
  }

  @DeleteMapping("/{codpar}/{codp}/{codimat}/{gestion}")
  public void eliminar(@PathVariable Integer codpar,
      @PathVariable Integer codp,
      @PathVariable Integer codimat,
      @PathVariable String gestion) {
    DictaPKModel id = new DictaPKModel();
    id.setParalelo(codpar);
    id.setDocente(codp);
    id.setMateria(codimat);
    id.setGestion(gestion);
    service.eliminar(id);
  }
}
