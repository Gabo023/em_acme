package com.examen.acme.presentacion.controladores;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.examen.acme.aplicacion.casosuso.entradas.IInsumoUseCase;
import com.examen.acme.dominio.entidades.Insumo;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/insumos")
@RequiredArgsConstructor
public class InsumoControlador {
	
	private final IInsumoUseCase useCase;
	
	@PostMapping
	public ResponseEntity<Insumo> crear(@RequestBody Insumo insumo){
		return ResponseEntity.ok(useCase.crear(insumo));
	}
	
	@GetMapping
	public ResponseEntity<List<Insumo>> listar(){
		return ResponseEntity.ok(useCase.listarTodos());
	}

}
