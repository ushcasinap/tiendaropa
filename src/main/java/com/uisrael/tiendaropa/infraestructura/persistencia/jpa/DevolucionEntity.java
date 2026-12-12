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
@Table(name = "devolucion")
public class DevolucionEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idDevolucion;

	private int idVenta;

	private LocalDateTime fechaSolicitud;

	private int idTipoDevolucion;

	private int idEstadoDevolucion;

	@Column(length = 200, nullable = false)
	private String motivo;

	private boolean prendaSinUso;

	private int idUsuario;

	@Column(length = 200)
	private String observacion;

}
