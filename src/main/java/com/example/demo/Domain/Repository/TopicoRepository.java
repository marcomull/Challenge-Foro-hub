package com.example.demo.Domain.Repository;

import com.example.demo.Domain.Entidad.Topico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface TopicoRepository extends JpaRepository<Topico, Long> {

    @Query("""
           SELECT t FROM Topico t 
           WHERE t.curso.nombre = :nombreCurso 
           AND YEAR(t.fechaCreacion) = :anio
           """)
    Page<Topico> buscarPorCursoYAnio(String nombreCurso, Integer anio, Pageable paginacion);

    boolean existsByTituloAndMensaje(String titulo, String mensaje);
}