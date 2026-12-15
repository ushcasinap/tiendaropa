package com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.Cliente;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.ClienteEntity;

@Mapper(componentModel = "spring")
public interface IClienteEntityPojoMapper {

	Cliente toDominio(ClienteEntity entity);
	ClienteEntity toEntity(Cliente clientePojo);

}
