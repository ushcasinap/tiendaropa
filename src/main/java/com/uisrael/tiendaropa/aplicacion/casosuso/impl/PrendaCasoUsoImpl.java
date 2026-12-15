package com.uisrael.tiendaropa.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IPrendaCasoUso;
import com.uisrael.tiendaropa.dominio.entidades.Prenda;
import com.uisrael.tiendaropa.dominio.repositorios.IPrendaRepositorio;

public class PrendaCasoUsoImpl implements IPrendaCasoUso {
	private final IPrendaRepositorio repositorio;

	public PrendaCasoUsoImpl(IPrendaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Prenda guardar(Prenda prenda) {
		return repositorio.guardar(prenda);
	}

	@Override
	public Prenda buscarId(int idPrenda) {
		return repositorio.buscarId(idPrenda).orElseThrow(() -> new RuntimeException("no encontrado"));
	}

	@Override
	public List<Prenda> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public Prenda actualizar(int idPrenda, Prenda prenda) {
		buscarId(idPrenda); // si no existe lanza "no encontrado"
		prenda.setIdPrenda(idPrenda);
		return repositorio.guardar(prenda);
	}

	@Override
	public void eliminar(int idPrenda) {
		repositorio.eliminar(idPrenda);
	}

}
