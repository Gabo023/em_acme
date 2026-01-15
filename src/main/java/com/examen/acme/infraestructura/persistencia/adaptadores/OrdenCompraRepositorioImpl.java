package com.examen.acme.infraestructura.persistencia.adaptadores;

import java.util.List;
import org.springframework.stereotype.Repository;
import com.examen.acme.dominio.entidades.OrdenCompra;
import com.examen.acme.dominio.repositorios.IOrdenCompraRepositorio;
import com.examen.acme.infraestructura.persistencia.jpa.OrdenCompraJpa;
import com.examen.acme.infraestructura.persistencia.mapeadores.IOrdenCompraJpaMapper;
import com.examen.acme.infraestructura.persistencia.repositorios.IOrdenCompraJpaRepository;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class OrdenCompraRepositorioImpl implements IOrdenCompraRepositorio {
	
	private final IOrdenCompraJpaRepository jpaRepository;
    private final IOrdenCompraJpaMapper mapper;
	
	@Override
	public OrdenCompra crearOrden(OrdenCompra orden) {
		
		OrdenCompraJpa entity = mapper.toEntity(orden);
		
		if(entity.getDetalles() != null) {
			entity.getDetalles().forEach(detalle -> detalle.setOrdenCompra(entity));
		}
		
		return mapper.toDomain(jpaRepository.save(entity));
	}
	
	@Override
	public List<OrdenCompra> listarOrdenes() {
		return mapper.toDomainList(jpaRepository.findAll());
	}

}
