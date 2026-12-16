package com.uisrael.tiendaropa.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.Marca;
import com.uisrael.tiendaropa.presentacion.dto.request.MarcaRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.MarcaResponseDTO;

@Mapper(componentModel = "spring")
public interface IMarcaDtoMapper {

	Marca toDomain(MarcaRequestDTO request); //transforma el DTO que llega de la web a pojo de dominio

	MarcaResponseDTO toResponseDto(Marca marcaPojo); //transforma el pojo de dominio a DTO de respuesta

}
