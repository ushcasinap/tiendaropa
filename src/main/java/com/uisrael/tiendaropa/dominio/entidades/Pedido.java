package com.uisrael.tiendaropa.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Pedido {

	private int idPedido;
	private String numeroPedido;
	private LocalDateTime fechaPedido;
	private int idCliente;
	private int idEstadoPedido;
	private int idTipoEntrega;
	private String direccionEntrega;
	private LocalDateTime fechaPago;
	private LocalDateTime fechaEnvio;
	private LocalDateTime fechaEntrega;
	private BigDecimal total;
	private Integer idUsuario;

	public Pedido() {

	}

	public int getIdPedido() {
		return idPedido;
	}

	public void setIdPedido(int idPedido) {
		this.idPedido = idPedido;
	}

	public String getNumeroPedido() {
		return numeroPedido;
	}

	public void setNumeroPedido(String numeroPedido) {
		this.numeroPedido = numeroPedido;
	}

	public LocalDateTime getFechaPedido() {
		return fechaPedido;
	}

	public void setFechaPedido(LocalDateTime fechaPedido) {
		this.fechaPedido = fechaPedido;
	}

	public int getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(int idCliente) {
		this.idCliente = idCliente;
	}

	public int getIdEstadoPedido() {
		return idEstadoPedido;
	}

	public void setIdEstadoPedido(int idEstadoPedido) {
		this.idEstadoPedido = idEstadoPedido;
	}

	public int getIdTipoEntrega() {
		return idTipoEntrega;
	}

	public void setIdTipoEntrega(int idTipoEntrega) {
		this.idTipoEntrega = idTipoEntrega;
	}

	public String getDireccionEntrega() {
		return direccionEntrega;
	}

	public void setDireccionEntrega(String direccionEntrega) {
		this.direccionEntrega = direccionEntrega;
	}

	public LocalDateTime getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(LocalDateTime fechaPago) {
		this.fechaPago = fechaPago;
	}

	public LocalDateTime getFechaEnvio() {
		return fechaEnvio;
	}

	public void setFechaEnvio(LocalDateTime fechaEnvio) {
		this.fechaEnvio = fechaEnvio;
	}

	public LocalDateTime getFechaEntrega() {
		return fechaEntrega;
	}

	public void setFechaEntrega(LocalDateTime fechaEntrega) {
		this.fechaEntrega = fechaEntrega;
	}

	public BigDecimal getTotal() {
		return total;
	}

	public void setTotal(BigDecimal total) {
		this.total = total;
	}

	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}

	@Override
	public String toString() {
		return "Pedido [idPedido=" + idPedido + ", numeroPedido=" + numeroPedido + ", fechaPedido=" + fechaPedido + ", idCliente=" + idCliente + ", idEstadoPedido=" + idEstadoPedido + ", idTipoEntrega=" + idTipoEntrega + ", direccionEntrega=" + direccionEntrega + ", fechaPago=" + fechaPago + ", fechaEnvio=" + fechaEnvio + ", fechaEntrega=" + fechaEntrega + ", total=" + total + ", idUsuario=" + idUsuario + "]";
	}

}
