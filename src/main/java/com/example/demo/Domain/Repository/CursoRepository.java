package com.example.demo.Domain.Repository;

import com.example.demo.Domain.Entidad.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}