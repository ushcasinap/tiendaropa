package com.uisrael.tiendaropa.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "detalle_venta")
public class DetalleVentaEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idDetalleVenta;

	private int idVenta;

	private int idVariante;

	private int cantidad;

	@Column(precision = 10, scale = 2, nullable = false)
	private BigDecimal precioUnitario;

	@Column(precision = 10, scale = 2, nullable = false)
	private BigDecimal subtotal;

}
