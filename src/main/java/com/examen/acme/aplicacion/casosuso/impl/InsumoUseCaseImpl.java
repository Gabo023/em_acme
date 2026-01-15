package com.examen.acme.aplicacion.casosuso.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examen.acme.aplicacion.casosuso.entradas.IInsumoUseCase;
import com.examen.acme.dominio.entidades.Insumo;
import com.examen.acme.dominio.repositorios.IInsumoRepositorio;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InsumoUseCaseImpl implements IInsumoUseCase {
	
	private final IInsumoRepositorio repositorio;

    @Override
    public Insumo crear(Insumo insumo) {
        return repositorio.guardar(insumo);
    }

    @Override
    public List<Insumo> listarTodos() {
        return repositorio.listarTodos();
    }

}
