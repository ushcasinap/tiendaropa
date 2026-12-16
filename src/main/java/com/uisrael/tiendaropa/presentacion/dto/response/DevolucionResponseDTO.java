package com.uisrael.tiendaropa.presentacion.dto.response;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class DevolucionResponseDTO {

	private int idDevolucion;
	private int idVenta;
	private LocalDateTime fechaSolicitud;
	private int idTipoDevolucion;
	private int idEstadoDevolucion;
	private String motivo;
	private boolean prendaSinUso;
	private int idUsuario;
	private String observacion;

}
