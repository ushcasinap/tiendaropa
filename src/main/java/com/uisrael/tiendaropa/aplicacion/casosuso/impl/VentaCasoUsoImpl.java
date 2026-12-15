package com.uisrael.tiendaropa.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IVentaCasoUso;
import com.uisrael.tiendaropa.dominio.entidades.Venta;
import com.uisrael.tiendaropa.dominio.repositorios.IVentaRepositorio;

public class VentaCasoUsoImpl implements IVentaCasoUso {
	private final IVentaRepositorio repositorio;

	public VentaCasoUsoImpl(IVentaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Venta guardar(Venta venta) {
		return repositorio.guardar(venta);
	}

	@Override
	public Venta buscarId(int idVenta) {
		return repositorio.buscarId(idVenta).orElseThrow(() -> new RuntimeException("no encontrado"));
	}

	@Override
	public List<Venta> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public Venta actualizar(int idVenta, Venta venta) {
		buscarId(idVenta); // si no existe lanza "no encontrado"
		venta.setIdVenta(idVenta);
		return repositorio.guardar(venta);
	}

	@Override
	public void eliminar(int idVenta) {
		repositorio.eliminar(idVenta);
	}

}
