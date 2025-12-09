package com.upc.apiemiliocapristan.Dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class EvaluacionDTO implements Serializable {
    Long ejcgId;
    Long ejcgNota;
    LocalDate ejcgFecha;
    String ejcgTipoEvaluacion;
    CursoDTO ejcgCurso;
}
