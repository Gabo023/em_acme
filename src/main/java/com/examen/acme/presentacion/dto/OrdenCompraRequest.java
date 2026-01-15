package com.examen.acme.presentacion.dto;

import java.util.List;
import lombok.Data;

@Data
public class OrdenCompraRequest {
    private Long proveedorId;
    private List<DetalleRequest> detalles;
    
    @Data
    public static class DetalleRequest {
        private Long insumoId;
        private Double cantidad;
        private Double costoUnitario;
    }
}
