package com.example.sistema_academico.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.sistema_academico.models.UsuarioModel;
import com.example.sistema_academico.repositories.UsuariosRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuariosService {

  @Autowired
  private UsuariosRepo usuariosRepo;

  // En tu servicio
  @Override
  public Page<UsuarioModel> getUsuarioPaginados(Pageable pageable) {
    Page<UsuarioModel> pageEntities = usuariosRepo.findAll(pageable);
    return pageEntities;
  }

}