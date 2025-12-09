package com.example.sistema_academico.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.sistema_academico.models.RolesModel;
import com.example.sistema_academico.repositories.RolesRepo;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RolesController {

  @Autowired
  private RolesRepo rolesRepo;

  // GET
  @GetMapping
  public List<RolesModel> ListarRoles() {
    return rolesRepo.findAll();
  }

  // POST
  @PostMapping
  public void GuardarRol(@RequestBody RolesModel rol) {
    rolesRepo.save(rol);
  }
  /*
   * // DELETE
   * 
   * @DeleteMapping("/{codr}")
   * public void EliminarRol(@PathVariable int codr) {
   * rolesRepo.deleteById(codr);
   * }
   * 
   * // PUT
   * 
   * @PutMapping("/{codr}")
   * public void ActualizarRol(@RequestBody RolesModel rol, @PathVariable int
   * codr) {
   * rol.setCodr(codr);
   * rolesRepo.save(rol);
   * }
   */
}