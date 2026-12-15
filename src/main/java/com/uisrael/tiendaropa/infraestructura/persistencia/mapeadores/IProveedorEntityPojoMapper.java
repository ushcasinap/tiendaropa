package com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.Proveedor;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.ProveedorEntity;

@Mapper(componentModel = "spring")
public interface IProveedorEntityPojoMapper {

	Proveedor toDominio(ProveedorEntity entity);
	ProveedorEntity toEntity(Proveedor proveedorPojo);

}
