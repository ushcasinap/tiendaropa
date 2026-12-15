package com.uisrael.tiendaropa.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.tiendaropa.aplicacion.casosuso.entrada.ICategoriaCasoUso;
import com.uisrael.tiendaropa.dominio.entidades.Categoria;
import com.uisrael.tiendaropa.dominio.repositorios.ICategoriaRepositorio;

public class CategoriaCasoUsoImpl implements ICategoriaCasoUso {
	private final ICategoriaRepositorio repositorio;

	public CategoriaCasoUsoImpl(ICategoriaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Categoria guardar(Categoria categoria) {
		return repositorio.guardar(categoria);
	}

	@Override
	public Categoria buscarId(int idCategoria) {
		return repositorio.buscarId(idCategoria).orElseThrow(() -> new RuntimeException("no encontrado"));
	}

	@Override
	public List<Categoria> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public Categoria actualizar(int idCategoria, Categoria categoria) {
		buscarId(idCategoria); // si no existe lanza "no encontrado"
		categoria.setIdCategoria(idCategoria);
		return repositorio.guardar(categoria);
	}

	@Override
	public void eliminar(int idCategoria) {
		repositorio.eliminar(idCategoria);
	}

}
