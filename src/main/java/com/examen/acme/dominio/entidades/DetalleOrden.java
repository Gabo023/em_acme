package com.examen.acme.dominio.entidades;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DetalleOrden {
	
	private Long id;
    private Double cantidad;
    private Double costoUnitario;
    private Double subtotal;
    
    private Insumo insumo;

}
