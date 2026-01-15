package com.examen.acme.aplicacion.casosuso.impl;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import com.examen.acme.aplicacion.casosuso.entradas.IOrdenCompraUseCase;
import com.examen.acme.dominio.entidades.OrdenCompra;
import com.examen.acme.dominio.repositorios.IOrdenCompraRepositorio;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrdenCompraUseCaseImpl implements IOrdenCompraUseCase {

    private final IOrdenCompraRepositorio repositorio;

    @Override
    public OrdenCompra generarOrden(OrdenCompra orden) {
        orden.setFechaEmision(LocalDateTime.now());
        
        orden.setEstado("PENDIENTE");
        
        if (orden.getDetalles() != null) {
            
            orden.getDetalles().forEach(detalle -> {
                if (detalle.getCantidad() != null && detalle.getCostoUnitario() != null) {
                    double sub = detalle.getCantidad() * detalle.getCostoUnitario();
                    detalle.setSubtotal(sub);
                }
            });

            double totalCalculado = orden.getDetalles().stream()
                .mapToDouble(detalle -> detalle.getSubtotal() != null ? detalle.getSubtotal() : 0.0)
                .sum();
                
            orden.setTotal(totalCalculado);
        }
        
        return repositorio.crearOrden(orden);
    }

    @Override
    public List<OrdenCompra> listarOrdenes() {
        return repositorio.listarOrdenes();
    }
}
