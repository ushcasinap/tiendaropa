package com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.VariantePrenda;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.VariantePrendaEntity;

@Mapper(componentModel = "spring")
public interface IVariantePrendaEntityPojoMapper {

	VariantePrenda toDominio(VariantePrendaEntity entity);
	VariantePrendaEntity toEntity(VariantePrenda variantePrendaPojo);

}
