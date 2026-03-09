package com.example.demo.Controller;

import com.example.demo.Domain.DTOs.DatosRegistroUsuario;
import com.example.demo.Domain.Entidad.Usuario;
import com.example.demo.Domain.Repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping
    @Transactional
    public ResponseEntity registrar(@RequestBody @Valid DatosRegistroUsuario datos) {
        var contrasenaCifrada = passwordEncoder.encode(datos.contrasena());
        var usuario = new Usuario(datos.nombre(), datos.correoElectronico(), contrasenaCifrada);
        repository.save(usuario);
        return ResponseEntity.ok("Usuario registrado con éxito");
    }
}