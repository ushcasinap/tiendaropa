package com.uisrael.tiendaropa.presentacion.dto.request;

import lombok.Data;

@Data
public class VariantePrendaRequestDTO {

	private int idVariante;
	private int idPrenda; 
	private String codigoVariante;
	private int idTalla;
	private int idColor;
	private int stock;
	private int stockMinimo;
	private boolean estado;

}
