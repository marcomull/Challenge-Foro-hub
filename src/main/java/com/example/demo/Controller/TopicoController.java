package com.example.demo.Controller;

import com.example.demo.Domain.DTOs.DatosActualizarTopico;
import com.example.demo.Domain.DTOs.DatosDetalleTopico;
import com.example.demo.Domain.DTOs.DatosListadoTopico;
import com.example.demo.Domain.DTOs.DatosRegistroTopico;
import com.example.demo.Domain.Entidad.Topico;
import com.example.demo.Domain.Repository.CursoRepository;
import com.example.demo.Domain.Repository.TopicoRepository;
import com.example.demo.Domain.Repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired private TopicoRepository repository;
    @Autowired private UsuarioRepository usuarioRepository;
    @Autowired private CursoRepository cursoRepository;

    @PostMapping
    @Transactional
    public ResponseEntity registrar(@RequestBody @Valid DatosRegistroTopico datos,
                                    UriComponentsBuilder uriBuilder) {
        var existeTopico = repository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje());
        if (existeTopico) {
            return ResponseEntity.badRequest().body("Ya existe un tópico con este título y mensaje.");
        }
        var autor = usuarioRepository.getReferenceById(datos.autorId());
        var curso = cursoRepository.getReferenceById(datos.cursoId());
        var topico = new Topico(datos, autor, curso);
        repository.save(topico);
        var uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(uri).body(new DatosDetalleTopico(topico));
    }

    @GetMapping
    public ResponseEntity<Page<DatosListadoTopico>> listar(
            @RequestParam(required = false) String nombreCurso,
            @RequestParam(required = false) Integer anio,
            @PageableDefault(size = 10, sort = "fechaCreacion", direction = Sort.Direction.ASC) Pageable paginacion) {
        Page<Topico> pagina;
        if (nombreCurso != null && anio != null) {
            pagina = repository.buscarPorCursoYAnio(nombreCurso, anio, paginacion);
        } else {
            pagina = repository.findAll(paginacion);
        }

        return ResponseEntity.ok(pagina.map(DatosListadoTopico::new));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity actualizar(@PathVariable Long id, @RequestBody @Valid DatosActualizarTopico datos) {
        var optionalTopico = repository.findById(id);
        if (optionalTopico.isPresent()) {
            var topico = optionalTopico.get();
            topico.actualizarInformacion(datos);
            return ResponseEntity.ok(new DatosDetalleTopico(topico));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity eliminar(@PathVariable Long id) {
        var optionalTopico = repository.findById(id);
        if (optionalTopico.isPresent()) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity detallar(@PathVariable Long id) {
        var optionalTopico = repository.findById(id);
        if (optionalTopico.isPresent()) {
            var topico = optionalTopico.get();
            return ResponseEntity.ok(new DatosDetalleTopico(topico));
        }
        return ResponseEntity.notFound().build();
    }
}