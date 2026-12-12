package com.uisrael.tiendaropa.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "pedido")
public class PedidoEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idPedido;

	@Column(length = 20, nullable = false, unique = true)
	private String numeroPedido;

	private LocalDateTime fechaPedido;

	private int idCliente;

	private int idEstadoPedido;

	private int idTipoEntrega;

	@Column(length = 200)
	private String direccionEntrega;

	private LocalDateTime fechaPago;

	private LocalDateTime fechaEnvio;

	private LocalDateTime fechaEntrega;

	@Column(precision = 10, scale = 2, nullable = false)
	private BigDecimal total;

	private Integer idUsuario;

}
