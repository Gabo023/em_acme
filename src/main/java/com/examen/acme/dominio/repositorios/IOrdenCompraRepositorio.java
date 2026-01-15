package com.examen.acme.dominio.repositorios;

import java.util.List;
import com.examen.acme.dominio.entidades.OrdenCompra;

public interface IOrdenCompraRepositorio {
	
	OrdenCompra crearOrden(OrdenCompra orden);
    List<OrdenCompra> listarOrdenes();
    
}
