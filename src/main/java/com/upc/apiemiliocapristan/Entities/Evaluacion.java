package com.upc.apiemiliocapristan.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Evaluacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ejcgId;
    private Long ejcgNota;
    private LocalDate ejcgFecha;
    private String ejcgTipoEvaluacion;

    @ManyToOne
    @JoinColumn(name = "curso_id")
    private Curso ejcgCurso;
}
