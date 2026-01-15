package com.examen.acme.infraestructura.persistencia.mapeadores;

import java.util.List;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.examen.acme.dominio.entidades.OrdenCompra;
import com.examen.acme.infraestructura.persistencia.jpa.OrdenCompraJpa;

@Mapper(componentModel = "spring", uses = {IDetalleOrdenJpaMapper.class})
public interface IOrdenCompraJpaMapper {
	
	@Mapping(source = "proveedor.id", target = "proveedorId")
    OrdenCompra toDomain(OrdenCompraJpa entity);

    @InheritInverseConfiguration
    @Mapping(source = "proveedorId", target = "proveedor.id")
    OrdenCompraJpa toEntity(OrdenCompra domain);
    
    List<OrdenCompra> toDomainList(List<OrdenCompraJpa> entities);

}
