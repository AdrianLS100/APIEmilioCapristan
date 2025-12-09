package com.upc.apiemiliocapristan.Repositories;

import com.upc.apiemiliocapristan.Entities.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}
