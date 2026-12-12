package com.uisrael.tiendaropa.infraestructura.persistencia.jpa;

import java.io.Serializable;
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
@Table(name = "cliente")
public class ClienteEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idCliente;

	@Column(length = 10, nullable = false, unique = true)
	private String cedula;

	@Column(length = 60, nullable = false)
	private String nombres;

	@Column(length = 60, nullable = false)
	private String apellidos;

	@Column(length = 100)
	private String correo;

	@Column(length = 15)
	private String telefono;

	@Column(length = 200)
	private String direccion;

	private int idClasificacion;

	private boolean estado;

	private LocalDateTime fechaRegistro;

}
