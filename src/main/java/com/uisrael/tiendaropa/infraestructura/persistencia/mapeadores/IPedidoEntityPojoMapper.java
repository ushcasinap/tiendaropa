package com.uisrael.tiendaropa.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.Pedido;
import com.uisrael.tiendaropa.infraestructura.persistencia.jpa.PedidoEntity;

@Mapper(componentModel = "spring")
public interface IPedidoEntityPojoMapper {

	Pedido toDominio(PedidoEntity entity);
	PedidoEntity toEntity(Pedido pedidoPojo);

}
