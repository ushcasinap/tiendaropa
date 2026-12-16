package com.uisrael.tiendaropa.presentacion.dto.request;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class PedidoRequestDTO {

	private int idPedido; 
	private String numeroPedido;
	private LocalDateTime fechaPedido;
	private int idCliente;
	private int idEstadoPedido;
	private int idTipoEntrega;
	private String direccionEntrega;
	private LocalDateTime fechaPago;
	private LocalDateTime fechaEnvio;
	private LocalDateTime fechaEntrega;
	private BigDecimal total;
	private Integer idUsuario;

}
