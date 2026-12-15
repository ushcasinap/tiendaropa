package com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.Venta;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.VentaEntity;

@Mapper(componentModel = "spring")
public interface IVentaEntityPojoMapper {

	Venta toDominio(VentaEntity entity);
	VentaEntity toEntity(Venta ventaPojo);

}
