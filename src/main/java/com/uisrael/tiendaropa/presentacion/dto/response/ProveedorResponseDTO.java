package com.uisrael.tiendaropa.presentacion.dto.response;

import lombok.Data;

@Data
public class ProveedorResponseDTO {

	private int idProveedor;
	private String ruc;
	private String razonSocial;
	private String telefono;
	private String correo;
	private String direccion;
	private boolean estado;

}
