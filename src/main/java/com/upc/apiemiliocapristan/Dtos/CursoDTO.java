package com.upc.apiemiliocapristan.Dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CursoDTO implements Serializable {
    Long ejcgId;
    String ejcgNombre;
}
