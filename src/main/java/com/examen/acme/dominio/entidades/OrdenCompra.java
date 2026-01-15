package com.examen.acme.dominio.entidades;

import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrdenCompra {

	private Long id;
    private LocalDateTime fechaEmision;
    private String estado;
    private Double total;
    
    private Long proveedorId;
    
    private List<DetalleOrden> detalles;
}
