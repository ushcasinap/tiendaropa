package com.uisrael.tiendaropa.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.VariantePrenda;
import com.uisrael.tiendaropa.presentacion.dto.request.VariantePrendaRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.VariantePrendaResponseDTO;

@Mapper(componentModel = "spring")
public interface IVariantePrendaDtoMapper {

	VariantePrenda toDomain(VariantePrendaRequestDTO request); //transforma el DTO que llega de la web a pojo de dominio

	VariantePrendaResponseDTO toResponseDto(VariantePrenda variantePrendaPojo); //transforma el pojo de dominio a DTO de respuesta

}
