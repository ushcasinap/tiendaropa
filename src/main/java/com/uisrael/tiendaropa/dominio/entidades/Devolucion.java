package com.uisrael.tiendaropa.dominio.entidades;

import java.time.LocalDateTime;

public class Devolucion {

	private int idDevolucion;
	private int idVenta;
	private LocalDateTime fechaSolicitud;
	private int idTipoDevolucion;
	private int idEstadoDevolucion;
	private String motivo;
	private boolean prendaSinUso;
	private int idUsuario;
	private String observacion;

	public Devolucion() {

	}

	public int getIdDevolucion() {
		return idDevolucion;
	}

	public void setIdDevolucion(int idDevolucion) {
		this.idDevolucion = idDevolucion;
	}

	public int getIdVenta() {
		return idVenta;
	}

	public void setIdVenta(int idVenta) {
		this.idVenta = idVenta;
	}

	public LocalDateTime getFechaSolicitud() {
		return fechaSolicitud;
	}

	public void setFechaSolicitud(LocalDateTime fechaSolicitud) {
		this.fechaSolicitud = fechaSolicitud;
	}

	public int getIdTipoDevolucion() {
		return idTipoDevolucion;
	}

	public void setIdTipoDevolucion(int idTipoDevolucion) {
		this.idTipoDevolucion = idTipoDevolucion;
	}

	public int getIdEstadoDevolucion() {
		return idEstadoDevolucion;
	}

	public void setIdEstadoDevolucion(int idEstadoDevolucion) {
		this.idEstadoDevolucion = idEstadoDevolucion;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public boolean isPrendaSinUso() {
		return prendaSinUso;
	}

	public void setPrendaSinUso(boolean prendaSinUso) {
		this.prendaSinUso = prendaSinUso;
	}

	public int getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getObservacion() {
		return observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	@Override
	public String toString() {
		return "Devolucion [idDevolucion=" + idDevolucion + ", idVenta=" + idVenta + ", fechaSolicitud=" + fechaSolicitud + ", idTipoDevolucion=" + idTipoDevolucion + ", idEstadoDevolucion=" + idEstadoDevolucion + ", motivo=" + motivo + ", prendaSinUso=" + prendaSinUso + ", idUsuario=" + idUsuario + ", observacion=" + observacion + "]";
	}

}
