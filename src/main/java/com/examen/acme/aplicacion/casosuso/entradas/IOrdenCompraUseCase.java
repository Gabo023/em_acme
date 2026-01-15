package com.examen.acme.aplicacion.casosuso.entradas;

import java.util.List;
import com.examen.acme.dominio.entidades.OrdenCompra;

public interface IOrdenCompraUseCase {
	
	OrdenCompra generarOrden(OrdenCompra orden);
	List<OrdenCompra> listarOrdenes();
	

}
