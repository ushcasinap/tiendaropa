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
@Table(name = "venta")
public class VentaEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idVenta;

	@Column(length = 20, nullable = false, unique = true)
	private String numeroComprobante;

	private LocalDateTime fechaVenta;

	private Integer idCliente;

	private int idUsuario;

	@Column(precision = 10, scale = 2, nullable = false)
	private BigDecimal subtotal;

	@Column(precision = 10, scale = 2, nullable = false)
	private BigDecimal iva;

	@Column(precision = 10, scale = 2, nullable = false)
	private BigDecimal total;

	private boolean estado;

}
