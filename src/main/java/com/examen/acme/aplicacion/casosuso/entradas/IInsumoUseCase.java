package com.examen.acme.aplicacion.casosuso.entradas;

import java.util.List;
import com.examen.acme.dominio.entidades.Insumo;

public interface IInsumoUseCase {
	
	Insumo crear(Insumo insumo);
	List<Insumo> listarTodos();

}
