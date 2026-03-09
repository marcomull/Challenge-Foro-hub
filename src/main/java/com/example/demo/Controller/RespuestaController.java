package com.example.demo.Controller;

import com.example.demo.Domain.DTOs.DatosRegistroRespuesta;
import com.example.demo.Domain.DTOs.DatosDetalleRespuesta;
import com.example.demo.Domain.Entidad.Topico;
import com.example.demo.Domain.Entidad.Usuario;
import com.example.demo.Domain.Entidad.Respuesta;
import com.example.demo.Domain.Repository.RespuestaRepository;
import com.example.demo.Domain.Repository.TopicoRepository;
import com.example.demo.Domain.Repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/respuestas")
public class RespuestaController {

    @Autowired private RespuestaRepository repository;
    @Autowired private TopicoRepository topicoRepository;
    @Autowired private UsuarioRepository usuarioRepository;

    @PostMapping
    @Transactional
    public ResponseEntity registrar(@RequestBody @Valid DatosRegistroRespuesta datos) {
        var topico = topicoRepository.getReferenceById(datos.topicoId());
        var autor = usuarioRepository.getReferenceById(datos.autorId());
        var respuesta = repository.save(new Respuesta(datos, topico, autor));
        return ResponseEntity.ok(new DatosDetalleRespuesta(respuesta));
    }
}