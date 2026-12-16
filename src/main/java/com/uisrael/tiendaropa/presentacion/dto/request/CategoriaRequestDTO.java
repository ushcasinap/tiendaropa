package com.uisrael.tiendaropa.presentacion.dto.request;

import lombok.Data;

@Data
public class CategoriaRequestDTO {

	private int idCategoria;
	private String nombre;
	private String descripcion;
	private boolean estado;

}
