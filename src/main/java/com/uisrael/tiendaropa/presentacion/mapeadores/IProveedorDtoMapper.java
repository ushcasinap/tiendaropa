package com.uisrael.tiendaropa.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.Proveedor;
import com.uisrael.tiendaropa.presentacion.dto.request.ProveedorRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.ProveedorResponseDTO;

@Mapper(componentModel = "spring")
public interface IProveedorDtoMapper {

	
	Proveedor toDomain(ProveedorRequestDTO request); //transforma el DTO que llega de la web a pojo de dominio

	ProveedorResponseDTO toResponseDto(Proveedor proveedorPojo); //transforma el pojo de dominio a DTO de respuesta

}
