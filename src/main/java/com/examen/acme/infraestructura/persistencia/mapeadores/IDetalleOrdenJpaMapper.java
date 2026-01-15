package com.examen.acme.infraestructura.persistencia.mapeadores;

import java.util.List;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.examen.acme.dominio.entidades.DetalleOrden;
import com.examen.acme.infraestructura.persistencia.jpa.DetalleOrdenJpa;

@Mapper(componentModel = "spring", uses = {IInsumoJpaMapper.class})
public interface IDetalleOrdenJpaMapper {
	
	@Mapping(target = "ordenCompra", ignore = true) 
    DetalleOrdenJpa toEntity(DetalleOrden domain);

    @InheritInverseConfiguration
    DetalleOrden toDomain(DetalleOrdenJpa entity);
    
    List<DetalleOrden> toDomainList(List<DetalleOrdenJpa> entities);
    List<DetalleOrdenJpa> toEntityList(List<DetalleOrden> domains);

}
