package com.uisrael.tiendaropa.dominio.entidades;

public class VariantePrenda {

	private int idVariante;
	private int idPrenda;
	private String codigoVariante;
	private int idTalla;
	private int idColor;
	private int stock;
	private int stockMinimo;
	private boolean estado;

	public VariantePrenda() {

	}

	public int getIdVariante() {
		return idVariante;
	}

	public void setIdVariante(int idVariante) {
		this.idVariante = idVariante;
	}

	public int getIdPrenda() {
		return idPrenda;
	}

	public void setIdPrenda(int idPrenda) {
		this.idPrenda = idPrenda;
	}

	public String getCodigoVariante() {
		return codigoVariante;
	}

	public void setCodigoVariante(String codigoVariante) {
		this.codigoVariante = codigoVariante;
	}

	public int getIdTalla() {
		return idTalla;
	}

	public void setIdTalla(int idTalla) {
		this.idTalla = idTalla;
	}

	public int getIdColor() {
		return idColor;
	}

	public void setIdColor(int idColor) {
		this.idColor = idColor;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public int getStockMinimo() {
		return stockMinimo;
	}

	public void setStockMinimo(int stockMinimo) {
		this.stockMinimo = stockMinimo;
	}

	public boolean isEstado() {
		return estado;
	}

	public void setEstado(boolean estado) {
		this.estado = estado;
	}

	@Override
	public String toString() {
		return "VariantePrenda [idVariante=" + idVariante + ", idPrenda=" + idPrenda + ", codigoVariante=" + codigoVariante + ", idTalla=" + idTalla + ", idColor=" + idColor + ", stock=" + stock + ", stockMinimo=" + stockMinimo + ", estado=" + estado + "]";
	}

}
