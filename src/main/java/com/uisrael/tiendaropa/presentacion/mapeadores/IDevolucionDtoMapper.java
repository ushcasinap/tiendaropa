package com.uisrael.tiendaropa.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.tiendaropa.dominio.entidades.Devolucion;
import com.uisrael.tiendaropa.presentacion.dto.request.DevolucionRequestDTO;
import com.uisrael.tiendaropa.presentacion.dto.response.DevolucionResponseDTO;

@Mapper(componentModel = "spring")
public interface IDevolucionDtoMapper {

	Devolucion toDomain(DevolucionRequestDTO request); //transforma el DTO que llega de la web a pojo de dominio

	DevolucionResponseDTO toResponseDto(Devolucion devolucionPojo); //transforma el pojo de dominio a DTO de respuesta

}
