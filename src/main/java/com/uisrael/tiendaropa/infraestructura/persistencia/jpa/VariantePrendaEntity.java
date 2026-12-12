package com.uisrael.tiendaropa.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "variante_prenda")
public class VariantePrendaEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idVariante;

	private int idPrenda;

	@Column(length = 30, nullable = false, unique = true)
	private String codigoVariante;

	private int idTalla;

	private int idColor;

	private int stock;

	private int stockMinimo;

	private boolean estado;

}
