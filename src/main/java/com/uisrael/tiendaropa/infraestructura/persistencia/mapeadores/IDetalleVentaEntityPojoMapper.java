package com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.DetalleVenta;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.DetalleVentaEntity;

@Mapper(componentModel = "spring")
public interface IDetalleVentaEntityPojoMapper {

	DetalleVenta toDominio(DetalleVentaEntity entity);
	DetalleVentaEntity toEntity(DetalleVenta detalleVentaPojo);

}
