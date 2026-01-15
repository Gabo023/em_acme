package com.examen.acme.presentacion.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.examen.acme.dominio.entidades.DetalleOrden;
import com.examen.acme.dominio.entidades.OrdenCompra;
import com.examen.acme.presentacion.dto.OrdenCompraRequest;

@Mapper(componentModel = "spring")
public interface IOrdenDtoMapper {

    // 1. Convierte la Orden (Cabecera)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaEmision", ignore = true)
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "total", ignore = true)
    @Mapping(target = "proveedorId", source = "proveedorId") 
    OrdenCompra toDomain(OrdenCompraRequest request);

    // 2. Convierte cada Detalle (Hijos)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "subtotal", ignore = true)
    @Mapping(target = "insumo.id", source = "insumoId") 
    // OJO: NO mapeamos 'ordenCompra' aquí para evitar errores, se hace en el repositorio
    DetalleOrden toDomainDetalle(OrdenCompraRequest.DetalleRequest request);
}