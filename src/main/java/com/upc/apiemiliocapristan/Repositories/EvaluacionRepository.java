package com.upc.apiemiliocapristan.Repositories;

import com.upc.apiemiliocapristan.Dtos.ReportDTO;
import com.upc.apiemiliocapristan.Entities.Evaluacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EvaluacionRepository extends JpaRepository<Evaluacion, Long> {
    @Query("SELECT new com.upc.apiemiliocapristan.Dtos.ReportDTO(c.ejcgNombre, AVG(e.ejcgNota)) " +
            "FROM Evaluacion e " +
            "JOIN e.ejcgCurso c " +
            "GROUP BY c.ejcgNombre")
    List<ReportDTO> listCount();
}
