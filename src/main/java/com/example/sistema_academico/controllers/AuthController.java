package com.example.sistema_academico.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.sistema_academico.config.JwtUtil;
import com.example.sistema_academico.dto.AuthResponseDto;
import com.example.sistema_academico.dto.LoginUserDto;
import com.example.sistema_academico.models.PersonalModel;
import com.example.sistema_academico.models.UsuarioModel;
import com.example.sistema_academico.repositories.UsuariosRepo;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  @Autowired
  private JwtUtil jwtUtil;

  @Autowired
  private UsuariosRepo usuariosRepo;

  @PostMapping("/login")
  public ResponseEntity<AuthResponseDto> login(@RequestBody LoginUserDto loginUserDto) {
    UsuarioModel usuario = usuariosRepo.findById(loginUserDto.getLogin())
        .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

    // 4. Genera el JWT
    String token = jwtUtil.generateToken(usuario.getLogin());

    // 5. Extraer el objeto Personal y el nombre corto
    PersonalModel personal = usuario.getPersonal();
    String nombre = (personal != null) ? personal.getNombre() : usuario.getLogin();

    // 5a. Obtener la cédula como String
    String cedulaString = null;
    if (personal != null && personal.getDatos() != null) {
      cedulaString = personal.getDatos().getCedula();
    }

    // 5b. Crear la lista de String de la cédula
    List<String> cedulaList = (cedulaString != null) ? Collections.singletonList(cedulaString)
        : Collections.emptyList();

    // 6. Construye la respuesta con los 6 argumentos
    AuthResponseDto responseDTO = new AuthResponseDto(token, usuario.getLogin(), nombre, cedulaList, personal,
        usuario.getRoleNames());

    return ResponseEntity.ok(responseDTO);
  }

}
