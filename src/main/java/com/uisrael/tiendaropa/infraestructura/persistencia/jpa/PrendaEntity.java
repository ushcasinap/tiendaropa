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
@Table(name = "prenda")
public class PrendaEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idPrenda;

	@Column(length = 20, nullable = false, unique = true)
	private String codigo;

	@Column(length = 100, nullable = false)
	private String nombre;

	@Column(length = 250)
	private String descripcion;

	@Column(precision = 10, scale = 2, nullable = false)
	private BigDecimal precio;

	private int idGenero;

	private int idCategoria;

	private int idMarca;

	private int idProveedor;

	private boolean estado;

	private LocalDateTime fechaRegistro;

}
