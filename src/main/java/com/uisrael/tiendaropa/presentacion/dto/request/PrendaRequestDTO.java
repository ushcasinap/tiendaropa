package com.uisrael.tiendaropa.presentacion.dto.request;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class PrendaRequestDTO {

	private int idPrenda;
	private String codigo;
	private String nombre;
	private String descripcion;
	private BigDecimal precio;
	private int idGenero;
	private int idCategoria;
	private int idMarca;
	private int idProveedor;
	private boolean estado;
	private LocalDateTime fechaRegistro;

}
