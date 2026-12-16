package com.uisrael.tiendaropa.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.Categoria;
import com.uisrael.tiendaropa.presentacion.dto.request.CategoriaRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.CategoriaResponseDTO;

@Mapper(componentModel = "spring")
public interface ICategoriaDtoMapper {

	
	Categoria toDomain(CategoriaRequestDTO request); //transforma el DTO que llega de la web a pojo de dominio

	CategoriaResponseDTO toResponseDto(Categoria categoriaPojo); //transforma el pojo de dominio a DTO de respuesta

}
