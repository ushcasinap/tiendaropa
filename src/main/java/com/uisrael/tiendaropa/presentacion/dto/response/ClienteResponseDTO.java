package com.uisrael.tiendaropa.presentacion.dto.response;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ClienteResponseDTO {

	private int idCliente; 
	private String cedula;
	private String nombres;
	private String apellidos;
	private String correo;
	private String telefono;
	private String direccion;
	private int idClasificacion;
	private boolean estado;
	private LocalDateTime fechaRegistro;

}
