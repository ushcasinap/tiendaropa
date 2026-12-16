package com.uisrael.tiendaropa.presentacion.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class VentaResponseDTO {

	private int idVenta;
	private String numeroComprobante;
	private LocalDateTime fechaVenta;
	private Integer idCliente;
	private int idUsuario;
	private BigDecimal subtotal;
	private BigDecimal iva;
	private BigDecimal total;
	private boolean estado;

}
