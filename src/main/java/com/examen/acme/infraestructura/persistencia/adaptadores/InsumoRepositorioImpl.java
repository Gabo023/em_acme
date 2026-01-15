package com.examen.acme.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import com.examen.acme.dominio.entidades.Insumo;
import com.examen.acme.dominio.repositorios.IInsumoRepositorio;
import com.examen.acme.infraestructura.persistencia.jpa.InsumoJpa;
import com.examen.acme.infraestructura.persistencia.mapeadores.IInsumoJpaMapper;
import com.examen.acme.infraestructura.persistencia.repositorios.IInsumoJpaRepository;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class InsumoRepositorioImpl implements IInsumoRepositorio{
	
	private final IInsumoJpaRepository jpaRepository;
    private final IInsumoJpaMapper mapper;

    @Override
    public Insumo guardar(Insumo insumo) {
        InsumoJpa entity = mapper.toEntity(insumo);
        return mapper.toDomain(jpaRepository.save(entity));
    }

    @Override
    public Optional<Insumo> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Insumo> listarTodos() {
        return mapper.toDomainList(jpaRepository.findAll());
    }

}
