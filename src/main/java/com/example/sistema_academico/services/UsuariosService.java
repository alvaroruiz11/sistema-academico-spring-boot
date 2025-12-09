package com.example.sistema_academico.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.sistema_academico.models.UsuarioModel;

@Service
public interface UsuariosService {
  Page<UsuarioModel> getUsuarioPaginados(Pageable pageable);
}
