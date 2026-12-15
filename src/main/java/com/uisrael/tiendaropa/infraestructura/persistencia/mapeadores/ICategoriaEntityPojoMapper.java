package com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.Categoria;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.CategoriaEntity;

@Mapper(componentModel = "spring")
public interface ICategoriaEntityPojoMapper {

	Categoria toDominio(CategoriaEntity entity);
	CategoriaEntity toEntity(Categoria categoriaPojo);

}
