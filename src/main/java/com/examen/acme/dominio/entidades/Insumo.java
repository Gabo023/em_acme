package com.examen.acme.dominio.entidades;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class Insumo {

	private Long id;
    private String codigo;
    private String nombre;
    private Double stockActual;
    private Double costoPromedio;
    
}
