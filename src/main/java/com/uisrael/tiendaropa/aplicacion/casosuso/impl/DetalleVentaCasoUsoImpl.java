package com.uisrael.tiendaropa.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IDetalleVentaCasoUso;
import com.uisrael.tiendaropa.dominio.entidades.DetalleVenta;
import com.uisrael.tiendaropa.dominio.repositorios.IDetalleVentaRepositorio;

public class DetalleVentaCasoUsoImpl implements IDetalleVentaCasoUso {
	private final IDetalleVentaRepositorio repositorio;

	public DetalleVentaCasoUsoImpl(IDetalleVentaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public DetalleVenta guardar(DetalleVenta detalleVenta) {
		return repositorio.guardar(detalleVenta);
	}

	@Override
	public DetalleVenta buscarId(int idDetalleVenta) {
		return repositorio.buscarId(idDetalleVenta).orElseThrow(() -> new RuntimeException("no encontrado"));
	}

	@Override
	public List<DetalleVenta> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public DetalleVenta actualizar(int idDetalleVenta, DetalleVenta detalleVenta) {
		buscarId(idDetalleVenta); // si no existe lanza "no encontrado"
		detalleVenta.setIdDetalleVenta(idDetalleVenta);
		return repositorio.guardar(detalleVenta);
	}

	@Override
	public void eliminar(int idDetalleVenta) {
		repositorio.eliminar(idDetalleVenta);
	}

}
