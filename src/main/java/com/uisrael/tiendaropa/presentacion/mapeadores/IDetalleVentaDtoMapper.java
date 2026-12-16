package com.uisrael.tiendaropa.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.DetalleVenta;
import com.uisrael.tiendaropa.presentacion.dto.request.DetalleVentaRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.DetalleVentaResponseDTO;

@Mapper(componentModel = "spring")
public interface IDetalleVentaDtoMapper {

	DetalleVenta toDomain(DetalleVentaRequestDTO request); //transforma el DTO que llega de la web a pojo de dominio

	DetalleVentaResponseDTO toResponseDto(DetalleVenta detalleVentaPojo); //transforma el pojo de dominio a DTO de respuesta

}
