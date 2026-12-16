package com.uisrael.tiendaropa.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.Venta;
import com.uisrael.tiendaropa.presentacion.dto.request.VentaRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.VentaResponseDTO;

@Mapper(componentModel = "spring")
public interface IVentaDtoMapper {

	Venta toDomain(VentaRequestDTO request); //transforma el DTO que llega de la web a pojo de dominio

	VentaResponseDTO toResponseDto(Venta ventaPojo); //transforma el pojo de dominio a DTO de respuesta

}
