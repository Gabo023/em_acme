package com.examen.acme.dominio.repositorios;

import java.util.List;
import java.util.Optional;
import com.examen.acme.dominio.entidades.Insumo;

public interface IInsumoRepositorio {

	Insumo guardar(Insumo insumo);
    Optional<Insumo> buscarPorId(Long id);
    List<Insumo> listarTodos();
    
}
