package com.examen.acme.presentacion.controladores;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examen.acme.aplicacion.casosuso.entradas.IOrdenCompraUseCase;
import com.examen.acme.dominio.entidades.OrdenCompra;
import com.examen.acme.presentacion.dto.OrdenCompraRequest;

import com.examen.acme.presentacion.mapeadores.IOrdenDtoMapper;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/ordenes")
@RequiredArgsConstructor
public class OrdenCompraControlador {
    
    private final IOrdenCompraUseCase useCase;
    private final IOrdenDtoMapper dtoMapper;

    @PostMapping
    public ResponseEntity<OrdenCompra> generarOrden(@RequestBody OrdenCompraRequest request) {
        OrdenCompra ordenDominio = dtoMapper.toDomain(request);
        
        OrdenCompra ordenGuardada = useCase.generarOrden(ordenDominio);
        
        return ResponseEntity.ok(ordenGuardada);
    }

    @GetMapping
    public ResponseEntity<List<OrdenCompra>> listar() {
        return ResponseEntity.ok(useCase.listarOrdenes());
    }
}
