package com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.Devolucion;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.DevolucionEntity;

@Mapper(componentModel = "spring")
public interface IDevolucionEntityPojoMapper {

	Devolucion toDominio(DevolucionEntity entity);
	DevolucionEntity toEntity(Devolucion devolucionPojo);

}
