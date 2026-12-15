package com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.Prenda;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.PrendaEntity;

@Mapper(componentModel = "spring")
public interface IPrendaEntityPojoMapper {

	Prenda toDominio(PrendaEntity entity);
	PrendaEntity toEntity(Prenda prendaPojo);

}
