package com.uisrael.tiendaropa.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.IVariantePrendaCasoUso;
import com.uisrael.tiendaropa.dominio.entidades.VariantePrenda;
import com.uisrael.tiendaropa.dominio.repositorios.IVariantePrendaRepositorio;

public class VariantePrendaCasoUsoImpl implements IVariantePrendaCasoUso {
	private final IVariantePrendaRepositorio repositorio;

	public VariantePrendaCasoUsoImpl(IVariantePrendaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public VariantePrenda guardar(VariantePrenda variantePrenda) {
		return repositorio.guardar(variantePrenda);
	}

	@Override
	public VariantePrenda buscarId(int idVariante) {
		return repositorio.buscarId(idVariante).orElseThrow(() -> new RuntimeException("no encontrado"));
	}

	@Override
	public List<VariantePrenda> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public VariantePrenda actualizar(int idVariante, VariantePrenda variantePrenda) {
		buscarId(idVariante); // si no existe lanza "no encontrado"
		variantePrenda.setIdVariante(idVariante);
		return repositorio.guardar(variantePrenda);
	}

	@Override
	public void eliminar(int idVariante) {
		repositorio.eliminar(idVariante);
	}

}
