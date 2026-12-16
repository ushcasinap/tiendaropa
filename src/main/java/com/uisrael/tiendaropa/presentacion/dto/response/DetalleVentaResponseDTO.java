package com.uisrael.tiendaropa.presentacion.dto.response;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class DetalleVentaResponseDTO {

	private int idDetalleVenta;
	private int idVenta;
	private int idVariante;
	private int cantidad;
	private BigDecimal precioUnitario;
	private BigDecimal subtotal;

}
