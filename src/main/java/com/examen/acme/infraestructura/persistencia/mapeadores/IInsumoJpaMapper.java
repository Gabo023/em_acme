package com.examen.acme.infraestructura.persistencia.mapeadores;

import java.util.List;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import com.examen.acme.dominio.entidades.Insumo;
import com.examen.acme.infraestructura.persistencia.jpa.InsumoJpa;

@Mapper(componentModel = "spring")
public interface IInsumoJpaMapper {
	
	Insumo toDomain(InsumoJpa entity);
    
    @InheritInverseConfiguration
    InsumoJpa toEntity(Insumo domain);
    
    List<Insumo> toDomainList(List<InsumoJpa> entities);

}
