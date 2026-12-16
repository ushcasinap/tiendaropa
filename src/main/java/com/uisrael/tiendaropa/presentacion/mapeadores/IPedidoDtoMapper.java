package com.uisrael.tiendaropa.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.Pedido;
import com.uisrael.tiendaropa.presentacion.dto.request.PedidoRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.PedidoResponseDTO;

@Mapper(componentModel = "spring")
public interface IPedidoDtoMapper {

	Pedido toDomain(PedidoRequestDTO request); //transforma el DTO que llega de la web a pojo de dominio

	PedidoResponseDTO toResponseDto(Pedido pedidoPojo); //transforma el pojo de dominio a DTO de respuesta

}
