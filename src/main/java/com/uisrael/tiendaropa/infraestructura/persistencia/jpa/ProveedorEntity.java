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
@Table(name = "proveedor")
public class ProveedorEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idProveedor;

	@Column(length = 13, nullable = false, unique = true)
	private String ruc;

	@Column(length = 100, nullable = false)
	private String razonSocial;

	@Column(length = 15)
	private String telefono;

	@Column(length = 100)
	private String correo;

	@Column(length = 200)
	private String direccion;

	private boolean estado;

}
