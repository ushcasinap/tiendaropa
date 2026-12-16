package com.uisrael.tiendaropa.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.Prenda;
import com.uisrael.tiendaropa.presentacion.dto.request.PrendaRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.PrendaResponseDTO;

@Mapper(componentModel = "spring")
public interface IPrendaDtoMapper {

	
	Prenda toDomain(PrendaRequestDTO request); //transforma el DTO que llega de la web a pojo de dominio

	PrendaResponseDTO toResponseDto(Prenda prendaPojo); //transforma el pojo de dominio a DTO de respuesta

}
