package com.uisrael.tiendaropa.presentacion.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class PrendaResponseDTO {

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
