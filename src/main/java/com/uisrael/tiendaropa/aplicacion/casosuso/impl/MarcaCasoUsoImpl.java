package com.uisrael.tiendaropa.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IMarcaCasoUso;
import com.uisrael.tiendaropa.dominio.entidades.Marca;
import com.uisrael.tiendaropa.dominio.repositorios.IMarcaRepositorio;

public class MarcaCasoUsoImpl implements IMarcaCasoUso {
	private final IMarcaRepositorio repositorio;

	public MarcaCasoUsoImpl(IMarcaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Marca guardar(Marca marca) {
		return repositorio.guardar(marca);
	}

	@Override
	public Marca buscarId(int idMarca) {
		return repositorio.buscarId(idMarca).orElseThrow(() -> new RuntimeException("no encontrado"));
	}

	@Override
	public List<Marca> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public Marca actualizar(int idMarca, Marca marca) {
		buscarId(idMarca); // si no existe lanza "no encontrado"
		marca.setIdMarca(idMarca);
		return repositorio.guardar(marca);
	}

	@Override
	public void eliminar(int idMarca) {
		repositorio.eliminar(idMarca);
	}

}
