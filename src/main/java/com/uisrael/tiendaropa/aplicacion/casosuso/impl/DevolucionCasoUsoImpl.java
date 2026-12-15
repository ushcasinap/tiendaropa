package com.uisrael.tiendaropa.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IDevolucionCasoUso;
import com.uisrael.tiendaropa.dominio.entidades.Devolucion;
import com.uisrael.tiendaropa.dominio.repositorios.IDevolucionRepositorio;

public class DevolucionCasoUsoImpl implements IDevolucionCasoUso {
	private final IDevolucionRepositorio repositorio;

	public DevolucionCasoUsoImpl(IDevolucionRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Devolucion guardar(Devolucion devolucion) {
		return repositorio.guardar(devolucion);
	}

	@Override
	public Devolucion buscarId(int idDevolucion) {
		return repositorio.buscarId(idDevolucion).orElseThrow(() -> new RuntimeException("no encontrado"));
	}

	@Override
	public List<Devolucion> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public Devolucion actualizar(int idDevolucion, Devolucion devolucion) {
		buscarId(idDevolucion); // si no existe lanza "no encontrado"
		devolucion.setIdDevolucion(idDevolucion);
		return repositorio.guardar(devolucion);
	}

	@Override
	public void eliminar(int idDevolucion) {
		repositorio.eliminar(idDevolucion);
	}

}
