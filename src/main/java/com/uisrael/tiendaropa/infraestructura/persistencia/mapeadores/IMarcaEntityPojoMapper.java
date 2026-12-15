package com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.Marca;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.MarcaEntity;

@Mapper(componentModel = "spring")
public interface IMarcaEntityPojoMapper {

	Marca toDominio(MarcaEntity entity);
	MarcaEntity toEntity(Marca marcaPojo);

}
