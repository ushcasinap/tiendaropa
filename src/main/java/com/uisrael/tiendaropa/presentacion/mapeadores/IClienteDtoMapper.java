package com.uisrael.tiendaropa.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.Cliente;
import com.uisrael.tiendaropa.presentacion.dto.request.ClienteRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.ClienteResponseDTO;

@Mapper(componentModel = "spring")
public interface IClienteDtoMapper {

	Cliente toDomain(ClienteRequestDTO request); //transforma el DTO que llega de la web a pojo de dominio

	ClienteResponseDTO toResponseDto(Cliente clientePojo); //transforma el pojo de dominio a DTO de respuesta

}
